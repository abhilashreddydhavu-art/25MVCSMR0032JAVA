/*package week4;
class googleAccount{
    int id;

    public int getId() {
        return id;
    }
    String pwd;

    public googleAccount(String pwd, int id) {
        this.pwd = pwd;
        this.id = id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
}

public class googleEx {
    public static void main(String[] args){

        googleAccount obj =new googleAccount(id:101,pwd:"1234");
        obj.setPwd("1111");
        System.out.println(obj.pwd);
    }
}
*/

package week4;

class GoogleAccount{
    int id;
    String pwd;

    public int getId() {
        return id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}


public class GoogleEx {
    public static void main(String[] args) {

        GoogleAccount obj =new GoogleAccount(101,"siddhu");
        obj.setPwd("1234");
        System.out.println(obj.pwd);
    }
}