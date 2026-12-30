public class WriteCommand implements Command {
    TextEditor editor;
    String value;
    WriteCommand(TextEditor editor,String value){
        this.editor=editor;
        this.value=value;
    }
    @Override 
    public  void execute(){
        editor.write(value);
    }
    @Override
    public void undo(){
        editor.delete(value.length());
    }
}
