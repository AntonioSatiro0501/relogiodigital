public class RelogioDigital{

    private int segundo;
    private int minuto;
    private int hora;

    public RelogioDigital(){ 

        this.hora = 0;
        this.minuto = 0;
        this.segundo = 0;
    }

    public RelogioDigital (int hora, int minuto, int segundo){

        setHora(hora);
        setMinuto(minuto);
        setSegundo(segundo);
    }

    public String getHorario(){

        return String.format("%02d:%02d:%02d", hora, minuto, segundo);

    }
    
    public void tick() {

        segundo++;
        if (segundo > 59) {

            segundo = 0;
            minuto ++;

            if (minuto > 59) {

                minuto = 0;
                hora++;

                if (hora > 23){

                    hora = 0;
                }
            }
        } 
    }

    public int getHora(){
        return hora;
    }

    public void setHora(int hora){
        if (hora >= 0 && hora < 24){
            this.hora = hora;
        }
    }

    public int getMinuto(){
        return minuto;
    }

    public void setMinuto(int minuto){
        if (minuto >= 0 && minuto < 60){
            this.minuto = minuto;
        }
    }

    public int getSegundo(){
        return segundo;
    }

    public void setSegundo(int segundo){
        if (segundo >= 0 && segundo < 60){
            this.segundo = segundo;
        }
    }

}