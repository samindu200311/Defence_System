import java.util.ArrayList;

public class Controller {
    private ArrayList<Wepones> wepones;
    Controller(){
        wepones=new ArrayList<>();

    }
    public void addWepon(Wepones wepones1){
        wepones.add(wepones1);
    }
    public void sendMessage(String name,String message){
        for(Wepones w1:wepones){
            if(w1.getName().equals(name)){
                w1.setMessage("Me",message);
            }else {
                w1.setMessage(name,message);
            }
        }

    }
    public void updateAll(int num){
        for(Wepones w1:wepones){
            w1.enableButtons(num);
        }
    }
    public void checkposition(boolean check){
        for(Wepones w1:wepones){
            w1.updateLabel(check);
        }
    }
}
