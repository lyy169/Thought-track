package BasicClass;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class ThoughtNode {
    private final Long id;
    private final LocalDateTime createdAt;
    private String content;
    private ThoughtType type;
    public ThoughtNode(Long id, ThoughtType type, String content) {
        this.id = id;
        this.type = type;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getContent() {
        return content;
    }

    public ThoughtType getType() {
        return type;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setType(ThoughtType type) {
        this.type = type;
    }
}
