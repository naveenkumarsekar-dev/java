import java.util.Stack;

public class EditorInvoker {

    Stack<Command> undoStack=new Stack<>();
    Stack<Command> redoStack=new Stack<>();

    void executeCommand(Command command){
        command.execute();
        undoStack.add(command);
        redoStack.clear();
    }
    
    void undo(){
        if(!undoStack.isEmpty()){
            Command command=undoStack.pop();
            command.undo();
            redoStack.add(command);

        }
       
    }
    void redo(){
        if(!redoStack.isEmpty()){
            Command command=redoStack.pop();
            command.execute();
            undoStack.add(command);
        }

    }


}
