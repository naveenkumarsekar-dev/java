public class Main {

    public static void main(String[] args){
        TextEditor editor=new TextEditor();
        EditorInvoker invoker=new EditorInvoker();
        invoker.executeCommand(new WriteCommand(editor, "Hello"));
        editor.display();
        invoker.undo();
        invoker.redo();
        invoker.executeCommand(new DeleteCommand(editor, 3));
        editor.display();
    }
}
