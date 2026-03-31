package defpackage;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f42 extends u32 {
    private static final int d = za2.m0;
    private w3 b;
    private qy1 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(gl0 gl0Var) {
            if (f42.this.c != null) {
                f42.this.c.b(gl0Var);
            }
            f42.this.c();
        }
    }

    public f42(Activity activity) {
        super(activity);
    }

    @Override // defpackage.u32
    protected View a() {
        View inflate = LayoutInflater.from(this.a).inflate(d, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(ma2.j3);
        recyclerView.h(new f(this.a, 1));
        w3 w3Var = new w3();
        this.b = w3Var;
        w3Var.X(new a());
        recyclerView.setAdapter(this.b);
        return inflate;
    }

    public f42 f(List list) {
        this.b.S(list);
        return this;
    }

    public f42 g(qy1 qy1Var) {
        this.c = qy1Var;
        return this;
    }
}
