package Service;

import Models.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TimeMachineAgencyService {

    public TimeMachineAgencyService(){}

        private ObservableList<Customer> customers = FXCollections.observableArrayList();

        public ObservableList<Customer> getCustomers() { return customers; }

        public void loadCustomers() {
            // TODO: Database call
            customers.clear();
            customers.add(new Customer(1, "Jens Jensen", "jens@example.dk"));
            customers.add(new Customer(2, "Mette Hansen", "mette@example.dk"));
        }

        public void addCustomer(Customer customer) { customers.add(customer); }
        public void deleteCustomer(Customer customer) { customers.remove(customer); }

}
