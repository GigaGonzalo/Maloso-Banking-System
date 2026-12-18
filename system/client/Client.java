

abstract sealed class Client{

    private String name;
    private String lastname;
    private String street;
    private String numberhouse;
    private String country;
    private String postalcode;
    private String birthday;
    private String statusaccount;
    private String rfc;
    private String email;
    private String levelaccount;
    private String products;
    //private String password; This in Product class
    //private String nip;       This in Product class

    public Client(String name, String lastname, String street, String numberhouse,
                  String country, String postalcode, String birthday, String statusaccount,
                  String rfc, String email, String levelaccount, String products){
        this.name = name;
        this.lastname = lastname;
        this.street = street;
        this.numberhouse = numberhouse;
        this.country = country;
        this.postalcode = postalcode;
        this.birthday = birthday;
        this.statusaccount = statusaccount;
        this.rfc = rfc;
        this.email = email;
        this.levelaccount = levelaccount;
        this.products = products;

    }

    protected String setName(String s_name){
        if(s_name != null){
            return s_name;
        } else {
            return;     // try-exception
        }
    }

    protected String setLastname(String s_lastname){
        if(s_lastname != null){
            return s_lastname;
        } else {
            return;     // try-excepion
        }
    }

    protected String setStreet(String s_street){
        if(s_street != null){
            return s_street;
        } else {
            return ;    // try-exception
        }
    }

    protected String setNumberhouse(String s_numberhouse){
        if(s_numberhouse != null){
            return s_numberhouse;
        } else {
            return;     // try-exception
        }
    }

    protected String setCountry(String s_country){
        if(s_country != null){
            return s_country;
        } else {
            return;     // try-exception
        }
    }

    protected String setPostalcode(String s_postalcode){
        if(s_postalcode != null){
            return s_postalcode;
        } else {
            return;     // try-exception
        }
    }

    protected String setBirthday(String s_birthday){
        if(s_birthday != null){
            return s_birthday;
        } else {
            return;     // try-exception
        }
    }

    protected String setStatusaccount(String s_status){
        if(s_status != null){
            return s_status;
        } else {
            return;     // try-exception
        }
    }

    protected String setRfc(String s_rfc){
        if(s_rfc != null){
            return s_rfc;
        } else {
            return;     // try-exception
        }
    }

    protected String setEmail(String s_email){
        if(s_email != null){
            return s_email;
        } else {
            return;
        }
    }

    protected String setLevelaccount(String s_level){
        if(s_level != null){
            return s_level;
        } else {
            return;
        }
    }

    protected void getName(){
        System.out.println("Name(s): " + name);
    }

    protected void getLastname(){
        System.out.println("Last name: " + lastname);
    }

    protected void getStreet(){
        System.out.println("Street: " + street);
    }

    protected void getNumberhouse(){
        System.out.println("Number house: " + numberhouse);
    }

    protected void getCountry(){
        System.out.println("Country: " + country);
    }

    protected void getPostalcode(){
        System.out.println("Postal code: " + postalcode);
    }

    protected void getDirection(){
        System.out.println("Direction: " + street + " " + numberhouse + " " + country " " + postalcode + " " );
    }

    protected void getBirthday(){
        System.out.println("Birthday: " + birthday);
    }

    protected void getStatusaccount(){
        System.out.println("Status Account: " + statusaccount);
    }
    protected void getRfc(){
        System.out.println("RFC: " + rfc);
    }

    protected void getEmail(){
        System.out.println("Email: " + email);
    }

    protected void getLevelaccount(){
        System.out.println("Level Account: " + levelaccount);
    }

    protected void getProducts(){
        System.out.println("Products: " + products);
    }

}
