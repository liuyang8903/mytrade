package defpackage;

import android.os.Parcelable;
import android.widget.ListView;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.metatrader4.tools.ExceptionHandler;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class i71 implements cb0 {
    private static final Map o = new HashMap();
    private final ListView m;
    private final int n;

    public i71(ListView listView, int i) {
        this.m = listView;
        this.n = i;
    }

    public void a(p61 p61Var) {
        p61Var.E().a(this);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void c(p61 p61Var) {
        bb0.f(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void d(p61 p61Var) {
        bb0.e(this, p61Var);
    }

    @Override // defpackage.cb0
    public void e(p61 p61Var) {
        try {
            if (this.m != null) {
                o.put(Integer.valueOf(this.n), this.m.onSaveInstanceState());
            }
        } catch (Throwable th) {
            ExceptionHandler.d(new Exception("Can't save ListView state.", th));
        }
    }

    @Override // defpackage.cb0
    public void g(p61 p61Var) {
        p61Var.E().d(this);
    }

    @Override // defpackage.cb0
    public void j(p61 p61Var) {
        try {
            Parcelable parcelable = (Parcelable) o.get(Integer.valueOf(this.n));
            ListView listView = this.m;
            if (listView == null || parcelable == null) {
                return;
            }
            listView.onRestoreInstanceState(parcelable);
        } catch (Throwable th) {
            ExceptionHandler.d(new Exception("Can't restore ListView state.", th));
        }
    }

    @Override // defpackage.cb0
    public /* synthetic */ void n(p61 p61Var) {
        bb0.a(this, p61Var);
    }
}
