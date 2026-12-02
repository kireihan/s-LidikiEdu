package beasiswa;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/** Antarmuka web: server HTTP bawaan JDK + halaman web/index.html. Memakai ulang seluruh kelas domain. */
public class WebMain {
    private static SelectionService svc = new SelectionService(SampleData.defaultScholarship());

    public static void main(String[] args) throws IOException {
        String envPort = System.getenv("PORT"); // dipakai layanan hosting (Render, Railway, dll.)
        int port = args.length > 0 ? Integer.parseInt(args[0]) : (envPort != null ? Integer.parseInt(envPort) : 8080);
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", WebMain::handle);
        server.start();
        String url = "http://localhost:" + port;
        System.out.println("Smart Scholarship Selection System berjalan di " + url + "  (Ctrl+C untuk berhenti)");
        try { if (java.awt.Desktop.isDesktopSupported()) java.awt.Desktop.getDesktop().browse(URI.create(url)); }
        catch (Exception | Error ignored) { }
    }

    private static synchronized void handle(HttpExchange ex) throws IOException {
        String path = ex.getRequestURI().getPath();
        String method = ex.getRequestMethod();
        try {
            if (method.equals("GET") && path.equals("/")) {
                Path f = Path.of("web", "index.html");
                if (!Files.exists(f)) { send(ex, 500, "text/plain; charset=utf-8", "web/index.html tidak ditemukan. Jalankan dari folder utama proyek."); return; }
                send(ex, 200, "text/html; charset=utf-8", Files.readString(f));
            } else if (method.equals("GET") && path.equals("/api/state")) {
                send(ex, 200, "application/json; charset=utf-8", stateJson());
            } else if (method.equals("POST") && path.startsWith("/api/")) {
                Map<String, String> form = parse(new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                action(path, form);
                send(ex, 200, "application/json; charset=utf-8", stateJson());
            } else {
                send(ex, 404, "text/plain; charset=utf-8", "Tidak ditemukan");
            }
        } catch (InvalidDataException | DuplicateApplicantException | NoSuchElementException | IllegalArgumentException e) {
            String msg = e instanceof NumberFormatException ? "Angka tidak valid: " + e.getMessage() : e.getMessage();
            send(ex, 400, "application/json; charset=utf-8", "{\"error\":\"" + esc(msg) + "\"}");
        } catch (Exception e) {
            send(ex, 500, "application/json; charset=utf-8", "{\"error\":\"" + esc("Kesalahan server: " + e) + "\"}");
        }
    }

    private static void action(String path, Map<String, String> f) throws IOException {
        switch (path) {
            case "/api/applicants" -> {
                Applicant a = new Applicant(f.getOrDefault("id", "").trim(), f.get("name"), f.get("email"),
                        Double.parseDouble(f.getOrDefault("gpa", "").trim().replace(',', '.')),
                        IncomeRange.fromLabel(f.getOrDefault("income", "")),
                        Integer.parseInt(f.getOrDefault("semester", "").trim()),
                        Integer.parseInt(f.getOrDefault("org", "0").trim()),
                        "on".equals(f.get("docs")) || "true".equals(f.get("docs")));
                for (String line : f.getOrDefault("achievements", "").split("\n")) {
                    if (line.isBlank()) continue;
                    int i = line.lastIndexOf(':');
                    if (i < 0) throw new InvalidDataException("Format prestasi: Judul:TINGKAT (KAMPUS/REGIONAL/NASIONAL/INTERNASIONAL)");
                    a.addAchievement(new Achievement(line.substring(0, i).trim(),
                            Achievement.Level.valueOf(line.substring(i + 1).trim().toUpperCase())));
                }
                svc.register(a);
            }
            case "/api/sample" -> { for (Applicant a : SampleData.applicants()) { try { svc.register(a); } catch (DuplicateApplicantException ignored) { } } }
            case "/api/verify" -> svc.verifyAll();
            case "/api/recommend" -> { svc.verifyAll(); svc.recommend(); }
            case "/api/reset" -> {
                int q = Integer.parseInt(f.getOrDefault("quota", "3").trim());
                svc = new SelectionService(SampleData.defaultScholarship(q));
            }
            case "/api/save" -> {
                List<Applicant> all = new ArrayList<>();
                List<Application> ranked = new ArrayList<>();
                for (Application a : svc.getAll()) {
                    all.add(a.getApplicant());
                    if (a.getRank() > 0 && (a.getStatus() == Status.DIREKOMENDASIKAN || a.getStatus() == Status.CADANGAN)) ranked.add(a);
                }
                ranked.sort(Comparator.comparingInt(Application::getRank));
                new java.io.File("data").mkdirs();
                CsvRepository repo = new CsvRepository("data/pelamar.csv");
                repo.saveApplicants(all);
                repo.saveResults(ranked, "data/hasil.csv");
            }
            default -> throw new NoSuchElementException("Aksi tidak dikenal: " + path);
        }
    }

    private static String stateJson() {
        Scholarship s = svc.getScholarship();
        StringBuilder b = new StringBuilder("{\"name\":\"").append(esc(s.getName())).append("\",\"quota\":").append(s.getQuota());
        b.append(",\"rules\":[");
        for (int i = 0; i < s.getRules().size(); i++) b.append(i > 0 ? "," : "").append('"').append(esc(s.getRules().get(i).getDescription())).append('"');
        b.append("],\"criteria\":[");
        for (int i = 0; i < s.getCriteria().size(); i++) {
            Criterion c = s.getCriteria().get(i);
            b.append(i > 0 ? "," : "").append("{\"name\":\"").append(esc(c.getName())).append("\",\"weight\":").append(c.getWeight()).append('}');
        }
        b.append("],\"applications\":[");
        List<Application> apps = svc.getAll();
        for (int i = 0; i < apps.size(); i++) {
            Application a = apps.get(i); Applicant p = a.getApplicant();
            b.append(i > 0 ? "," : "").append("{\"id\":\"").append(esc(p.getId())).append("\",\"name\":\"").append(esc(p.getName()))
             .append("\",\"email\":\"").append(esc(p.getEmail())).append("\",\"gpa\":").append(p.getGpa())
             .append(",\"income\":\"").append(esc(p.getIncomeRange().getLabel())).append("\"").append(",\"semester\":").append(p.getSemester())
             .append(",\"org\":").append(p.getOrganizationCount()).append(",\"docs\":").append(p.isDocumentsComplete())
             .append(",\"achievements\":[");
            for (int k = 0; k < p.getAchievements().size(); k++) {
                Achievement x = p.getAchievements().get(k);
                b.append(k > 0 ? "," : "").append('"').append(esc(x.getTitle() + " (" + x.getLevel() + ")")).append('"');
            }
            b.append("],\"status\":\"").append(a.getStatus()).append("\",\"score\":").append(a.getScore())
             .append(",\"rank\":").append(a.getRank()).append(",\"failed\":[");
            for (int k = 0; k < a.getFailedRules().size(); k++) b.append(k > 0 ? "," : "").append('"').append(esc(a.getFailedRules().get(k))).append('"');
            b.append("]}");
        }
        return b.append("]}").toString();
    }

    private static Map<String, String> parse(String body) {
        Map<String, String> m = new HashMap<>();
        for (String pair : body.split("&")) {
            if (pair.isEmpty()) continue;
            int i = pair.indexOf('=');
            String k = URLDecoder.decode(i < 0 ? pair : pair.substring(0, i), StandardCharsets.UTF_8);
            String v = i < 0 ? "" : URLDecoder.decode(pair.substring(i + 1), StandardCharsets.UTF_8);
            m.put(k, v);
        }
        return m;
    }

    private static String esc(String s) {
        if (s == null) return "";
        StringBuilder b = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> b.append("\\\"");
                case '\\' -> b.append("\\\\");
                case '\n' -> b.append("\\n");
                case '\r' -> { }
                case '\t' -> b.append(' ');
                default -> { if (c < 0x20) b.append(' '); else b.append(c); }
            }
        }
        return b.toString();
    }

    private static void send(HttpExchange ex, int code, String type, String body) throws IOException {
        byte[] data = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", type);
        ex.sendResponseHeaders(code, data.length);
        ex.getResponseBody().write(data);
        ex.close();
    }
}
