package com.auction;

public class App {
    public static void main(String[] args) {
        AuctionService service = new AuctionService();

        service.placeBid("Alice", 100);
        service.placeBid("Bob", 300);
        service.placeBid("Charlie", 200);

        Bid highest = service.getHighestBid();

        System.out.println("Highest Bidder: " + highest.getBidder());
        System.out.println("Amount: " + highest.getAmount());
    }
}