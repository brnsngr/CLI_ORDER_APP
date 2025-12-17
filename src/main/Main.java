package main;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    static List<Order>  orderList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Order order1 = new Order("ONLINE", 4);
        Order order2 = new Order("SHOP", 2);
        Order order3 = new Order("WAREHOUSE",7);
        Order order4 = new Order("ONLINE", 6);
        Order order5 = new Order("SHOP", 5);
        Order order6 = new Order("WAREHOUSE",9);


        orderList.add(order1);
        orderList.add(order2);
        orderList.add(order3);
        orderList.add(order4);
        orderList.add(order5);
        orderList.add(order6);

        boolean loopValue = true;

        while (loopValue) {

            System.out.println(" 0.Exit");
            System.out.println(" 1.Show Orders");
            System.out.println(" 2.Add Order");
            System.out.println(" 3.Delete Order");
            System.out.println(" 4.Update Order");
            System.out.println("please select ops:");
            String str = scanner.nextLine();
            int answer = Integer.parseInt(str);
            String orderNo;
            switch (answer) {
                case 1:
                    System.out.println(" 1.ONLINE");
                    System.out.println(" 2.SHOP");
                    System.out.println(" 3.WAREHOUSE");
                    System.out.println(" 4.ALL");
                    System.out.println("Enter Type:");
                    int typeNo = Integer.parseInt(scanner.nextLine());
                    showList(orderList,typeNo);
                    break;
                case 2:
                    System.out.println("Starting Add Value OP");
                    String type = checkAndGetValue("type");
                    String count_str = checkAndGetValue("count");
                    int count = Integer.parseInt(count_str);
                    Order order = new Order(type, count);
                    add(order);
                    break;
                case 3:
                    System.out.println("Starting Delete Order");
                    System.out.println("Please enter order ID:");
                    orderNo = scanner.nextLine();
                    deleteOrder(orderNo);
                    break;
                case 4:
                    System.out.println("Please enter order ID:");
                    orderNo = scanner.nextLine();
                    System.out.println("Please enter key and value(for example: count=500):");
                    String option = scanner.nextLine();
                    changeOrder(orderNo, option);
                    break;
                default:
                    System.out.println("Exit App");
                    loopValue = false;



            }
        }


    }

    public static void showList(List<Order> orders,int typeNo){
        List<Order> filteredOrders = null;

        switch (typeNo){
            case 1:
                filteredOrders = filter(orderList,"ONLINE");
                break;
            case 2:
                filteredOrders = filter(orderList,"SHOP");
                break;
            case 3:
                filteredOrders = filter(orderList,"WAREHOUSE");
                break;
            case 4:
                filteredOrders = orders;
                break;
        }
        for (Order order : filteredOrders){
            System.out.println(order.toString());
        }
        System.out.println("Total Count: "+calculateTotalCount(filteredOrders));
        System.out.println("Total Amount: "+calculateTotalAmount(filteredOrders));

    }

    public static List<Order> filter(List<Order> orders,String type){
        List<Order> filteredOrders = orderList.stream().filter(o -> o.getType() == type).collect(Collectors.toList());
        return filteredOrders;
    }

    public static void add(Order order){
        orderList.add(order);
    }

    public static String checkAndGetValue(String variableName){
        String strValue = "";
        String typeVariableName = "type";
        if(typeVariableName.equals(variableName)){
            OrderType[] orderTypes = OrderType.values();

            boolean result = false;
            do {
                System.out.println("pls write type value");
                strValue = scanner.nextLine();
                for (OrderType orderType : orderTypes){
                    boolean equals = orderType.getStrValue().equals(strValue);
                    if(equals){
                        result = equals;
                        strValue = orderType.name();
                        break;
                    }
                }

            }while (!result);


        }else {
            boolean result = false;

            do {
                System.out.println("pls write count value");
                strValue = scanner.nextLine();
                int value = Integer.valueOf(strValue);
                result = value > 0 && value < 100;
            }while (!result);

        }
        return strValue;
    }
    public static int calculateTotalCount(List<Order> orders){
        int count = 0;
        for (Order order : orders){
            count += order.getCount();
        }
        return count;
    }

    public static double calculateTotalAmount(List<Order> orders){
        double amount = 0;
        for (Order order : orders){
            amount += order.getAmount();
        }
        return amount;

    }

    public static void deleteOrder(String orderNo){
        orderList.removeIf(order -> order.getOrderNo().equals(orderNo));
    }
    public static void changeOrder(String orderNo,String option){
        Order order = null;
        String key="";
        String value="";
        for(Order o : orderList){
            if(o.getOrderNo().equals(orderNo)){
                order = o;
                break;
            }
        }
        String[] parts = option.split("=");
        key =  parts[0];
        value = parts[1];
        key = key.trim();
        value = value.trim();
        if(order == null){
            System.out.println("order is null");
        }
        switch (key){
            case "type":
                order.setType(value);
                break;
            case "count":
                order.setCount(Integer.parseInt(value));
                break;
            default:
                System.out.println(key + " is not a valid option");
        }


    }


}