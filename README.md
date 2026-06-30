One-to-Many Mapping (Practical Notes)
Definition
One parent entity can have multiple child entities.
Each child belongs to only one parent.

Example:

Employee
   |
   | One-to-Many
   ↓
Address

or

Customer
   |
   | One-to-Many
   ↓
Accounts
Real-Time Banking Example
Customer
   |
   ├── Savings Account
   ├── Checking Account
   └── Fixed Deposit Account

One customer can own multiple accounts.

Parent Controls Child

In most applications, we first retrieve the parent using its ID.

Example:

Customer customer = customerRepository.findById(id).orElseThrow(...);

Then we perform operations on the child.

Operations Through Parent
✅ Create parent with multiple children.
✅ Retrieve parent with all children.
✅ Add a new child.
✅ Update child details.
✅ Remove a child.
✅ Delete parent (children are also deleted if CascadeType.ALL is used).
Example in Banking

Find Customer (ID = 101)

↓

Retrieve all Accounts

↓

Add a new Savings Account

↓

Close a Checking Account

↓

Save Customer

The changes to the child accounts are persisted because they belong to the customer.

JPA Mapping
Parent
@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
private List<Address> addresses;
Child
@ManyToOne
@JoinColumn(name = "employee_id")
private Employee employee;
CascadeType.ALL

When the parent is saved, updated, or deleted, the same operation is automatically applied to the child entities.

Interview Point

One-to-Many is used when one entity owns multiple related records.

Examples:

Customer → Accounts
Account → Transactions
Loan → EMI Payments
Customer → Addresses
Employee → Addresses
Easy Formula to Remember
Parent ID
    ↓
Find Parent
    ↓
Get Child List
    ↓
Create / Read / Update / Delete Child
    ↓
Save Parent
