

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

    
}
