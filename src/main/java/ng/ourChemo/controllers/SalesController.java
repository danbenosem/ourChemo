package ng.ourChemo.controllers;

import ng.ourChemo.data.models.Sale;
import ng.ourChemo.dto.CreateSaleRequest;
import ng.ourChemo.exception.AuthenticationException;
import ng.ourChemo.exception.InsufficientStockException;
import ng.ourChemo.exception.MedicineNotFoundException;
import ng.ourChemo.exception.ValidationException;
import ng.ourChemo.services.SalesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    private SalesService salesService;

    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    @PostMapping
    public ResponseEntity<Object> createSale(@RequestBody CreateSaleRequest request) {
        try {
            Sale sale = salesService.createSale(request);
            return new ResponseEntity<Object>(sale, HttpStatus.OK);
        } catch (AuthenticationException exception) {
            return new ResponseEntity<Object>(exception.getMessage(), HttpStatus.UNAUTHORIZED);
        } catch (MedicineNotFoundException exception) {
            return new ResponseEntity<Object>(exception.getMessage(), HttpStatus.NOT_FOUND);
        } catch (InsufficientStockException exception) {
            return new ResponseEntity<Object>(exception.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (ValidationException exception) {
            return new ResponseEntity<Object>(exception.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<Object> findAllSales() {
        ArrayList<Sale> sales = salesService.findAllSales();
        return new ResponseEntity<Object>(sales, HttpStatus.OK);
    }
}
