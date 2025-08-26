public class TestaRelogio{
    public static void main(String[] args){
        
        RelogioDigital r2 = new RelogioDigital(10, 8, 59);

        while(true){

            System.out.println(r2.getHorario());
            try {
                Thread.sleep(100);
            }catch (InterruptedException e) {
                System.exit(0);
            }
        
            r2.tick();
        }
    }
}