package main;

public enum OrderType {
    ONLINE("online"),
    SHOP("shop"),
    WAREHOUSE("warehouse");

    private String strValue;

    OrderType(String strValue) {
        this.strValue = strValue;
    }

    public String getStrValue() {
        return strValue;
    }
}