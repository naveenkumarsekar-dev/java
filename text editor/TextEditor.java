public class TextEditor {
    StringBuilder text=new StringBuilder();
    void write(String value){
        text.append(value);
    }
    void delete(int length){
        text.delete(text.length()-length,text.length());
    }
    void display(){
        System.out.println(text);
    }
}
