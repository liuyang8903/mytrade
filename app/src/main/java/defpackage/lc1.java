package defpackage;

import android.os.Parcelable;
import android.widget.ListView;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.metatrader4.tools.ExceptionHandler;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lc1 implements ad0 {
    private static final Map o = new HashMap();
    private final ListView m;
    private final int n;

    public lc1(ListView listView, int i) {
        this.m = listView;
        this.n = i;
    }

    public void a(ob1 ob1Var) {
        ob1Var.G().a(this);
    }

    @Override // defpackage.ad0
    public /* synthetic */ void c(ob1 ob1Var) {
        zc0.e(this, ob1Var);
    }

    @Override // defpackage.ad0
    public /* synthetic */ void e(ob1 ob1Var) {
        zc0.d(this, ob1Var);
    }

    @Override // defpackage.ad0
    public void g(ob1 ob1Var) {
        try {
            if (this.m != null) {
                o.put(Integer.valueOf(this.n), this.m.onSaveInstanceState());
            }
        } catch (Throwable th) {
            ExceptionHandler.d(new Exception("Can't save ListView state.", th));
        }
    }

    @Override // defpackage.ad0
    public void j(ob1 ob1Var) {
        ob1Var.G().d(this);
    }

    @Override // defpackage.ad0
    public void l(ob1 ob1Var) {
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

    @Override // defpackage.ad0
    public /* synthetic */ void q(ob1 ob1Var) {
        zc0.a(this, ob1Var);
    }
}
