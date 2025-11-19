<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>Invoice ${invoice.invoiceNumber}</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Arial', sans-serif;
            font-size: 12px;
            line-height: 1.6;
            color: #333;
            padding: 40px;
        }
        
        .invoice-header {
            margin-bottom: 40px;
            border-bottom: 3px solid #2c3e50;
            padding-bottom: 20px;
        }
        
        .invoice-title {
            font-size: 32px;
            font-weight: bold;
            color: #2c3e50;
            margin-bottom: 10px;
        }
        
        .company-info {
            float: left;
            width: 50%;
        }
        
        .invoice-meta {
            float: right;
            width: 45%;
            text-align: right;
        }
        
        .clearfix::after {
            content: "";
            display: table;
            clear: both;
        }
        
        .section-title {
            font-size: 14px;
            font-weight: bold;
            color: #2c3e50;
            margin-bottom: 10px;
            margin-top: 20px;
        }
        
        .info-block {
            margin-bottom: 20px;
        }
        
        .info-line {
            margin-bottom: 5px;
        }
        
        .label {
            font-weight: bold;
            color: #555;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 30px;
            margin-bottom: 30px;
        }
        
        thead {
            background-color: #2c3e50;
            color: white;
        }
        
        th {
            padding: 12px;
            text-align: left;
            font-weight: bold;
        }
        
        td {
            padding: 10px 12px;
            border-bottom: 1px solid #ddd;
        }
        
        tbody tr:hover {
            background-color: #f5f5f5;
        }
        
        .text-right {
            text-align: right;
        }
        
        .text-center {
            text-align: center;
        }
        
        .totals-section {
            float: right;
            width: 300px;
            margin-top: 20px;
        }
        
        .total-row {
            display: flex;
            justify-content: space-between;
            padding: 8px 0;
            border-bottom: 1px solid #ddd;
        }
        
        .total-row.grand-total {
            font-size: 16px;
            font-weight: bold;
            background-color: #2c3e50;
            color: white;
            padding: 12px;
            border: none;
            margin-top: 10px;
        }
        
        .footer {
            margin-top: 60px;
            padding-top: 20px;
            border-top: 1px solid #ddd;
            text-align: center;
            color: #777;
            font-size: 11px;
        }
    </style>
</head>
<body>
    <div class="invoice-header clearfix">
        <div class="invoice-title">INVOICE</div>
        <div class="company-info">
            <div class="section-title">${invoice.companyName}</div>
            <#if invoice.companyAddress??>
                <div class="info-line">${invoice.companyAddress}</div>
            </#if>
            <#if invoice.companyPhone??>
                <div class="info-line">Phone: ${invoice.companyPhone}</div>
            </#if>
            <#if invoice.companyEmail??>
                <div class="info-line">Email: ${invoice.companyEmail}</div>
            </#if>
        </div>
        <div class="invoice-meta">
            <div class="info-line"><span class="label">Invoice #:</span> ${invoice.invoiceNumber}</div>
            <div class="info-line"><span class="label">Date:</span> ${invoice.invoiceDate}</div>
            <#if invoice.dueDate??>
                <div class="info-line"><span class="label">Due Date:</span> ${invoice.dueDate}</div>
            </#if>
        </div>
    </div>
    
    <div class="clearfix">
        <div class="info-block">
            <div class="section-title">Bill To:</div>
            <div class="info-line"><strong>${invoice.customerName}</strong></div>
            <#if invoice.customerAddress??>
                <div class="info-line">${invoice.customerAddress}</div>
            </#if>
            <#if invoice.customerPhone??>
                <div class="info-line">Phone: ${invoice.customerPhone}</div>
            </#if>
            <#if invoice.customerEmail??>
                <div class="info-line">Email: ${invoice.customerEmail}</div>
            </#if>
        </div>
    </div>
    
    <table>
        <thead>
            <tr>
                <th style="width: 50%;">Description</th>
                <th class="text-center" style="width: 15%;">Quantity</th>
                <th class="text-right" style="width: 17.5%;">Unit Price</th>
                <th class="text-right" style="width: 17.5%;">Total</th>
            </tr>
        </thead>
        <tbody>
            <#list invoice.items as item>
                <tr>
                    <td>${item.description}</td>
                    <td class="text-center">${item.quantity}</td>
                    <td class="text-right">$${item.price?string["0.00"]}</td>
                    <td class="text-right">$${item.total?string["0.00"]}</td>
                </tr>
            </#list>
        </tbody>
    </table>
    
    <div class="clearfix">
        <div class="totals-section">
            <div class="total-row">
                <span>Subtotal:</span>
                <span>$${invoice.subtotal?string["0.00"]}</span>
            </div>
            <#if invoice.taxRate??>
                <div class="total-row">
                    <span>Tax (${invoice.taxRate}%):</span>
                    <span>$${invoice.taxAmount?string["0.00"]}</span>
                </div>
            </#if>
            <div class="total-row grand-total">
                <span>TOTAL:</span>
                <span>$${invoice.total?string["0.00"]}</span>
            </div>
        </div>
    </div>
    
    <div class="footer">
        <p>Thank you for your business!</p>
        <p>Please make payment by the due date.</p>
    </div>
</body>
</html>
