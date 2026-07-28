package urlShortner;


public class User {
    private int userId;
    private String userName;
    private String password;

    public User(int id, String name, String credentials){
        userId = id;
        userName =  name;
        password = credentials;
    }

    public void setName(String name){
        userName = name;
    }

    public String getName(){
        return userName;
    }

    public void setPassword(String credentials){
        //add few validations
        password = credentials;
    }

}

public class urlShortner{
    pulic String compressUrl(String url){  //needs implementation
        return result;
    }

    /*when user hit the url, i should be redirecting right?
        so, will i be returning and make a get request? if makeing getRequest from here
        how do i return the result? oh god this i like serverside processing? is it even required

    */
    public String getUrl(String url){
        return ...;
    }
}

public class Url{
    private String generatedUrl;
    private String originalUrl;
    private timeStamp creationDate;
    private timeStamp expiaryDate;
    private String urlId;
    private String userId;

    public Url(String url, String creator){
        originalUrl = url;
        userId = creator;
        generatedUrl = urlSystem.compressUrl;
        creationDate = timeStamp.now();
        expiaryDate = creationDate + 356 days;
        urlId = Random number
    }
}

public class UrlShortner{

    public static void main(String[] args){
        
    }
}