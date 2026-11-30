package net.elhaidyousef.customerservice.commands.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Yousef ELHAID
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCustomerRequestDTO {
    private String name;
    private String address;
    private String email;
    private String phone;
}
