package exercise15;

public class Arquivo {

    private String repo;
    private String commit;

    public Arquivo(String repo, String commit) {
        setRepo(repo);
        setCommit(commit);
    }

    public String getRepo() {
        return repo;
    }

    private void setRepo(String repo) {
        if (repo == null || repo.isBlank()) {
            throw new IllegalArgumentException("O nome do repositório não pode ser nulo ou vazio.");
        }
        this.repo = repo.trim();
    }

    public String getCommit() {
        return commit;
    }

    private void setCommit(String commit) {
        if (commit == null || commit.isBlank()) {
            throw new IllegalArgumentException("O commit não pode ser nulo ou vazio.");
        }
        this.commit = commit.trim();
    }
}