package com.example.hospitalmanagement.service;
import com.example.hospitalmanagement.models.Bill;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class BillService {

    private static final Logger logger =  LoggerFactory.getLogger(BillService.class);

    public List<Bill> getBills(){
        try{
            System.out.println("Getting all bills");
            return null;
        } catch(Exception e){
            System.out.println("Error message " +  e.getMessage());
            logger.error("An error occured while getting all bills {}",e.getMessage());
            return null;
        }
    }

    public Bill createBill(@RequestBody Bill bill){
        try{
            System.out.println("Creating a new Bill ");
            return bill;
        }  catch(Exception e){
            System.out.println("Error message " +  e.getMessage());
            logger.error("An error occured while creating a new Bill {}",e.getMessage());
            return null;
        }
    }

    public Bill getBillById(@RequestParam Long id){
        try{
            System.out.println("Getting a bill with id " + id);
            return null;
        }  catch(Exception e){
            System.out.println("Error message " +  e.getMessage());
            logger.error("An error occured while getting a bill with ID {} {}",id,e.getMessage());
            return null;
        }
    }

    public void deleteBillById(@RequestParam Long id){
        try{
            System.out.println("Deleting a bill with id " + id);
        } catch(Exception e){
            System.out.println("Error message " +  e.getMessage());
            logger.error("An error occured while deleting bill with ID {} {}",id,e.getMessage());
        }
    }

    public void updateBill(@RequestParam Long id, @RequestBody Bill bill){
        try{
            System.out.println("Updating a bill with id " + id);
        } catch(Exception e){
            System.out.println("Error message " +  e.getMessage());
            logger.error("An error occured while updating bill with ID {} {}",id,e.getMessage());
        }
    }
}
