package com.rohan.rideprofit;
public final class Profit {
 public static double emi(double principal,double annual,int months){
 if(!Double.isFinite(principal+annual)||principal<0||annual<0||months<=0) throw new IllegalArgumentException();
 double r=annual/1200; return r==0?principal/months:principal*r/(1-Math.pow(1+r,-months));
 }
 public static double net(double fare,double paid,double pickup,double petrol,double mileage,double commission,double fixed,double extra){
 if(!Double.isFinite(fare+paid+pickup+petrol+mileage+commission+fixed+extra)||fare<0||paid<0||pickup<0||petrol<0||mileage<=0||commission<0||commission>=100||fixed<0||extra<0) throw new IllegalArgumentException();
 return fare*(1-commission/100)-(paid+pickup)*petrol/mileage-fixed-extra;
 }
}