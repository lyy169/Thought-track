package BasicClass;

import java.time.LocalDateTime;

public class ThoughtEdge {
    private final long id;
    private final ThoughtNode source;
    private final ThoughtNode target;
    private final LocalDateTime createdAt;
    private String content;
    public ThoughtEdge(
            Long id,
            ThoughtNode source,
            ThoughtNode target, LocalDateTime createAt,
            String content) {

        this.id = id;
        this.source = source;
        this.target = target;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public long getId() {
        return id;
    }

    public ThoughtNode getSource() {
        return source;
    }

    public ThoughtNode getTarget() {
        return target;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
