public class Client {
    private String name;
    private String idNumber;
    private String email;
   
    public Client(String name, String idNumber, String email) {
        this.name = name;
        this.idNumber = idNumber;
        this.email = email;
    }
    public String getIdNumber() {
        return idNumber;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Client )) return false;

        Client other = (Client) obj;
        return this.idNumber.equals(other.idNumber);
    }
    @Override
    public String toString() {
        return name + " (" + idNumber + ")";
    }
}

    
