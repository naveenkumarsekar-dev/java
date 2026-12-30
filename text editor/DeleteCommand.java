public class DeleteCommand implements Command {
    TextEditor editor;
    String deletedText;
    int length;
    DeleteCommand(TextEditor editor,int length){
        this.editor=editor;
        this.length=length;
    }
    @Override
    public void execute(){
        int start=editor.text.length()-length;
        deletedText=editor.text.substring(start);
        editor.delete(length);
    }
     @Override 
     public void undo(){
        editor.write(deletedText);
     }

}
