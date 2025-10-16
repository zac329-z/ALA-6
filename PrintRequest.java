public class PrintRequest implements Comparable<PrintRequest>{
    private int id;
    private String group;
    private long size;

    public PrintRequest(int i, String gr, long s){
        id = i;
        group = gr;
        size = s;
    }

    public int getID(){return id;}
    public String getGroup(){return group;}
    public long getSize(){return size;}

    public void setID(int i){id = i;}
    public void setGroup(String gr){group = gr;}
    public void setSize(long s){size = s;}

    public String toString(){
        return String.format("%-10d\t%-5s\t%-10d",id,group,size);
    }
    public int compareTo(PrintRequest pr){
        int pr1 = this.priority();
        int pr2 = pr.priority();
        return pr1-pr2;
    }
    private int priority(){
        String[] groups = {"root","admin","user","batch"};
        for(int i=0;i<groups.length;i++){
            if(this.group.equals(groups[i])){
                return i;
            }
        }
        return -1;
    }

}
