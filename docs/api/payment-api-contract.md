POST /api/payments/process

| Parameter    | Type   | Required | Description                                                          |
| ------------ | ------ | -------- | -------------------------------------------------------------------- |
| `type`       | string | Yes      | Payment type. Supported values: `creditcard`, `upi`.                 |
| `amount`     | number | Yes      | Amount to be processed.                                              |
| `cardNumber` | string | No       | Card number for credit card payments. Required if `type=creditcard`. |
| `upiId`      | string | No       | UPI ID for UPI payments. Required if `type=upi`.                     |

Request Examples
1. Credit Card Payment
  
   curl -X POST "http://localhost:8080/api/payments/process?type=creditcard&amount=1500&cardNumber=1234567812345678"

2. UPI Payment

   curl -X POST "http://localhost:8080/api/payments/process?type=upi&amount=800&upiId=user@upi"

   Response Examples
1. Credit Card Payment
   Response Body:

Processing Credit Card payment of ₹1500.0 using card: ****-****-****-5678

2. UPI Payment
   Response Body:

Processing UPI payment of ₹800.0 via UPI ID: user@upi


| HTTP Code | Message                                      | When it occurs                                                                |
| --------- | -------------------------------------------- | ----------------------------------------------------------------------------- |
| 400       | Missing required parameter for payment type. | `cardNumber` not provided for `creditcard` or `upiId` not provided for `upi`. |
| 500       | Internal server error.                       | Unexpected server-side failure.                                               |




