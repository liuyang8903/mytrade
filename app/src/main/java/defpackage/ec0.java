package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.TimePicker;
import java.util.Calendar;
import java.util.TimeZone;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ec0 implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    private a m;
    private androidx.appcompat.app.a n;
    private long o = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void h(long j);
    }

    public static ec0 a(Context context, int i) {
        ec0 ec0Var = new ec0();
        try {
            zh1 zh1Var = new zh1(context);
            zh1Var.R(i);
            zh1Var.B(true);
            zh1Var.N("Ok", ec0Var);
            zh1Var.I(R.string.cancel, ec0Var);
            zh1Var.T(View.inflate(context, R.layout.dialog_datetime, null));
            ec0Var.b(zh1Var.a());
            return ec0Var;
        } catch (NullPointerException unused) {
            Journal.add("GUI", "Data picker not supported on device");
            return null;
        }
    }

    public void b(androidx.appcompat.app.a aVar) {
        this.n = aVar;
        aVar.setOnDismissListener(this);
    }

    public void c(a aVar) {
        this.m = aVar;
    }

    public void d(long j) {
        this.o = j;
    }

    public void e() {
        Calendar calendar;
        Window window;
        androidx.appcompat.app.a aVar = this.n;
        if (aVar != null) {
            aVar.show();
            if (!ml1.j() && (window = this.n.getWindow()) != null) {
                window.setLayout(-1, -2);
            }
            TimePicker timePicker = (TimePicker) this.n.findViewById(R.id.timepicker);
            DatePicker datePicker = (DatePicker) this.n.findViewById(R.id.datepicker);
            if (timePicker == null || datePicker == null) {
                return;
            }
            timePicker.setIs24HourView(Boolean.TRUE);
            if (this.o == 0) {
                calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis() + 660000);
            } else {
                calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                calendar.setTimeInMillis(this.o);
            }
            timePicker.setCurrentHour(Integer.valueOf(calendar.get(11)));
            timePicker.setCurrentMinute(Integer.valueOf(calendar.get(12)));
            datePicker.init(calendar.get(1), calendar.get(2), calendar.get(5), null);
            this.o = 0L;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            this.o = 0L;
            return;
        }
        if (i != -1) {
            return;
        }
        DatePicker datePicker = (DatePicker) this.n.findViewById(R.id.datepicker);
        TimePicker timePicker = (TimePicker) this.n.findViewById(R.id.timepicker);
        datePicker.clearFocus();
        timePicker.clearFocus();
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth(), timePicker.getCurrentHour().intValue(), timePicker.getCurrentMinute().intValue(), 0);
        this.o = calendar.getTimeInMillis();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        a aVar = this.m;
        if (aVar != null) {
            aVar.h(this.o);
        }
        this.o = 0L;
    }
}
