/**
 * نظام إدارة سجل القيد المدرسي الذكي
 * إصدار: 2.0 (احترافي)
 * الوظائف: معالجة البيانات، التحقق، الطباعة، والتفاعل البصري
 */

// 1. تعريف العناصر الأساسية من الواجهة
const inputFields = {
    name: document.getElementById('in-name'),
    id: document.getElementById('in-id'),
    father: document.getElementById('in-father'),
    mother: document.getElementById('in-mother'),
    birth: document.getElementById('in-birth'),
    nationality: document.getElementById('in-nationality')
};

const outputFields = {
    name: document.getElementById('out-name'),
    idTop: document.getElementById('out-id-top'),
    father: document.getElementById('out-father'),
    mother: document.getElementById('out-mother'),
    birth: document.getElementById('out-birth'),
    nationality: document.getElementById('out-nationality')
};

// 2. وظيفة التحديث اللحظي (Live Sync)
// هذه الميزة تجعل البيانات تظهر في السجل أثناء كتابتك في لوحة التحكم
Object.keys(inputFields).forEach(key => {
    inputFields[key].addEventListener('input', () => {
        const value = inputFields[key].value.trim();
        
        // تحديث الحقل المقابل في السجل
        if (key === 'id') {
            outputFields.idTop.innerText = value || '......';
        } else {
            outputFields[key].innerText = value || '......';
        }
        
        // إضافة تأثير نبض بسيط عند التغيير
        outputFields[key === 'id' ? 'idTop' : key].style.color = '#e67e22';
        setTimeout(() => {
            outputFields[key === 'id' ? 'idTop' : key].style.color = '#000';
        }, 500);
    });
});

// 3. وظيفة تحديث السجل وتثبيته
function updateSheet() {
    // التحقق من وجود اسم الطالب على الأقل
    if (!inputFields.name.value) {
        showNotification("يرجى إدخال اسم الطالب أولاً!", "error");
        inputFields.name.focus();
        return;
    }

    // إرسال إشعار نجاح
    showNotification("تم تحديث بيانات السجل بنجاح ✿", "success");
    
    // إضافة حركة دخول ناعمة للسجل
    const printableArea = document.getElementById('printable-area');
    printableArea.style.opacity = '0';
    setTimeout(() => {
        printableArea.style.transition = 'opacity 0.8s ease';
        printableArea.style.opacity = '1';
    }, 100);
}

// 4. وظيفة الطباعة الاحترافية
function printRecord() {
    // التأكد من إغلاق أي نوافذ منبثقة قبل الطباعة
    console.log("جاري تجهيز السجل للطباعة...");
    
    // إضافة فئة (Class) مؤقتة للجسم لتحسين مظهر الطباعة
    document.body.classList.add('printing-mode');
    
    window.print();
    
    // إزالة الفئة بعد الانتهاء
    window.onafterprint = () => {
        document.body.classList.remove('printing-mode');
        showNotification("اكتملت عملية الطباعة", "success");
    };
}

// 5. نظام التنبيهات المخصص (Custom Notifications)
function showNotification(message, type) {
    // إنشاء عنصر التنبيه
    const toast = document.createElement('div');
    toast.innerText = message;
    
    // تنسيق التنبيه عبر JS (لضمان عمله دون الاعتماد الكلي على CSS خارجي)
    Object.assign(toast.style, {
        position: 'fixed',
        bottom: '20px',
        left: '50%',
        transform: 'translateX(-50%)',
        padding: '12px 25px',
        borderRadius: '30px',
        color: 'white',
        fontWeight: 'bold',
        fontSize: '14px',
        zIndex: '9999',
        boxShadow: '0 5px 15px rgba(0,0,0,0.2)',
        transition: 'all 0.4s ease',
        opacity: '0'
    });

    // لون التنبيه حسب النوع
    toast.style.backgroundColor = (type === 'success') ? '#2ecc71' : '#e74c3c';

    document.body.appendChild(toast);

    // حركات الظهور والاختفاء
    setTimeout(() => {
        toast.style.opacity = '1';
        toast.style.bottom = '40px';
    }, 100);

    setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.bottom = '20px';
        setTimeout(() => toast.remove(), 400);
    }, 3000);
}

// 6. إضافة وظيفة لمسح الحقول (Clear Form)
function resetForm() {
    if(confirm("هل أنت متأكد من مسح كافة البيانات المدخلة؟")) {
        Object.values(inputFields).forEach(input => input.value = '');
        Object.values(outputFields).forEach(output => output.innerText = '......');
        showNotification("تم إعادة تعيين النموذج", "success");
    }
}

// 7. تشغيل المؤثرات عند تحميل الصفحة
window.onload = () => {
    console.log("نظام سجل القيد جاهز للعمل...");
    // تأثير ظهور تدريجي للمحتوى
    document.querySelector('.main-wrapper').style.opacity = '0';
    setTimeout(() => {
        document.querySelector('.main-wrapper').style.transition = 'opacity 1s ease';
        document.querySelector('.main-wrapper').style.opacity = '1';
    }, 200);
};