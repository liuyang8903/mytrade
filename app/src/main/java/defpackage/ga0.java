package defpackage;

import android.app.AlertDialog;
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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ga0 implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    private a m;
    private AlertDialog n;
    private long o = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void h(long j);
    }

    public static ga0 a(Context context, int i) {
        ga0 ga0Var = new ga0();
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(i);
            builder.setCancelable(true);
            builder.setPositiveButton("Ok", ga0Var);
            builder.setNegativeButton(R.string.cancel, ga0Var);
            builder.setView(View.inflate(context, R.layout.dialog_datetime, null));
            ga0Var.b(builder.create());
            return ga0Var;
        } catch (NullPointerException unused) {
            Journal.add("GUI", "Data picker not supported on device");
            return null;
        }
    }

    public void b(AlertDialog alertDialog) {
        this.n = alertDialog;
        alertDialog.setOnDismissListener(this);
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
        AlertDialog alertDialog = this.n;
        if (alertDialog != null) {
            alertDialog.show();
            if (!of1.j() && (window = this.n.getWindow()) != null) {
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
