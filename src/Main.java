import BasicClass.ThoughtEdge;
import BasicClass.ThoughtGraph;
import BasicClass.ThoughtNode;
import BasicClass.ThoughtType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     ThoughtGraph neno = new ThoughtGraph();
     ThoughtNode first =  neno.AddNode(ThoughtType.IDEA,"什么代码需要用ai编写");
     ThoughtNode second = neno.AddNode(ThoughtType.IDEA,"如何评价代码的价值最好与程序员结合理解");
     ThoughtNode third = neno.AddNode(ThoughtType.IDEA,"什么代码我需要能写,什么代码我需要能看就行,这还取决于我的境界");
     neno.AddEdge(first,second,"对需求进行挖掘");
     neno.AddEdge(second,third,"应该从哪个角度去理解和学习");
     neno.removeNode(first);
     first.setContent("如何理解学习中的需求");
     neno.printGraph();
     System.out.println(first.getContent());
    }


}