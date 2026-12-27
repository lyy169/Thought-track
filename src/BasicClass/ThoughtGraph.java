package BasicClass;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ThoughtGraph {

    private final Map<Long, ThoughtNode> nodes = new HashMap<>();

    private final Map<Long, ThoughtEdge> edges = new HashMap<>();

    private long nextNodeId = 1;

    private long nextEdgeId = 1;

    public Map<Long, ThoughtNode> getNodes() {
        return nodes;
    }

    public Map<Long, ThoughtEdge> getEdges() {
        return edges;
    }

    public long getNextNodeId() {
        return nextNodeId;
    }

    public long getNextEdgeId() {
        return nextEdgeId;
    }

    public void setNextNodeId(long nextNodeId) {
        this.nextNodeId = nextNodeId;
    }

    public void setNextEdgeId(long nextEdgeId) {
        this.nextEdgeId = nextEdgeId;
    }
    public ThoughtNode AddNode(ThoughtType thoughtType,String content)
    {
        ThoughtNode node = new ThoughtNode(nextNodeId++,thoughtType,content);
        nodes.put(node.getId(),node);
        return node;
    }
    public ThoughtEdge AddEdge(ThoughtNode source,ThoughtNode target,String content)
    {
        if(nodes.get(source.getId())!=source||nodes.get(target.getId())!=target)
        {
            throw new IllegalArgumentException("节点不属于当前图");
        }
        ThoughtEdge edge = new ThoughtEdge(nextEdgeId++,source,target, LocalDateTime.now(),content);
        edges.put(edge.getId(),edge);
        return edge;
    }
    public void printGraph() {

        System.out.println("========== 思维节点 ==========");

        for (ThoughtNode node : nodes.values()) {
            System.out.println(
                    node.getId() + " | " +
                            node.getType() + " | " +
                            node.getContent()
            );
        }

        System.out.println("========== 思维连线 ==========");

        for (ThoughtEdge edge : edges.values()) {
            System.out.println(
                    edge.getSource().getContent()
                            + " --[" + edge.getContent() + "]--> "
                            + edge.getTarget().getContent()
            );
        }
    }
    //删除节点
    public boolean removeNode(ThoughtNode node){
        if(!nodes.containsKey(node.getId()))
        {
            return false;
        }
        //创建一个集合
        List<Long> deleteList = new ArrayList<>();
        for(ThoughtEdge edge:edges.values()){
            if(edge.getSource().getId().equals(node.getId())||edge.getTarget().getId().equals(node.getId()))
            {
                deleteList.add(edge.getId());
            }
        }
        for(Long edgeId:deleteList)
        {
            removeEdge(edgeId);
        }
        nodes.remove(node.getId());
        return true;
    }

    public boolean removeEdge(Long edgeId) {
        return edges.remove(edgeId) != null;
    }

}