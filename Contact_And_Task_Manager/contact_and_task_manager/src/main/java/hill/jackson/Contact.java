package hill.jackson;

public class Contact extends Item {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        setName(name);
        setPhone(phone);
        setEmail(email);
    }

    public void setName(String name) {
        try {
            this.name = name;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getName() {
        return this.name;
    }

    public void setPhone(String phone) {
        try {
            this.phone = phone;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getPhone() {
        return this.phone;
    }

    public void setEmail(String email) {
        try {
            this.email = email;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getEmail() {
        return this.email;
    }

    public String build() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getName() + "<->");
        sb.append(this.getPhone() + "<->");
        sb.append(this.getEmail() + "<->");

        return sb.toString();
    }
    @Override 
    public String toString() {
        return this.name + " | " + this.phone + " | " + this.email;
    }
}
