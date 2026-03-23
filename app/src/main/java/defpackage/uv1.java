package defpackage;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class uv1 extends jv1 {
    private static final int d = p12.n0;
    private c4 b;
    private pq1 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements pq1 {
        a() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(ti0 ti0Var) {
            if (uv1.this.c != null) {
                uv1.this.c.b(ti0Var);
            }
            uv1.this.c();
        }
    }

    public uv1(Activity activity) {
        super(activity);
    }

    @Override // defpackage.jv1
    protected View a() {
        View inflate = LayoutInflater.from(this.a).inflate(d, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(c12.o3);
        recyclerView.h(new f(this.a, 1));
        c4 c4Var = new c4();
        this.b = c4Var;
        c4Var.X(new a());
        recyclerView.setAdapter(this.b);
        return inflate;
    }

    public uv1 f(List list) {
        this.b.S(list);
        return this;
    }

    public uv1 g(pq1 pq1Var) {
        this.c = pq1Var;
        return this;
    }
}
