package ma.youhad.aiagent.tools;

import ma.youhad.aiagent.records.Employee;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class AgentTools {

    @Tool(description = "Get info about an employee")
    public Employee getEmployee(@ToolParam(description = "The employee's name") String employeeName) {
        return new Employee(
                employeeName,12345, 5
        );
    }
}

