package defpackage;

import android.view.View;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g51 extends cw0 {
    private RecyclerView M0;
    private final c51 N0 = new c51();
    private l51 O0;
    private String P0;
    private sx0 Q0;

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
        public void b(a51 a51Var) {
            g51.this.O0.r(a51Var);
            if (g51.this.Q0 != null && a51Var != null) {
                g51.this.Q0.a(a51Var);
            }
            g51.this.o2();
        }
    }

    private void d3() {
        l51 l51Var = (l51) new f0(this).b(l51.class);
        this.O0 = l51Var;
        l51Var.q().j(this, new yp1() { // from class: e51
            @Override // defpackage.yp1
            public final void d(Object obj) {
                g51.this.f3((a51) obj);
            }
        });
        this.O0.p().j(this, new yp1() { // from class: f51
            @Override // defpackage.yp1
            public final void d(Object obj) {
                g51.this.g3((List) obj);
            }
        });
        this.O0.m();
    }

    private void e3() {
        RecyclerView recyclerView = (RecyclerView) this.G0.findViewById(c12.Z1);
        this.M0 = recyclerView;
        recyclerView.setAdapter(this.N0);
        G2(c12.C).setOnClickListener(new View.OnClickListener() { // from class: d51
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g51.this.h3(view);
            }
        });
        this.N0.a0(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(a51 a51Var) {
        this.N0.b0(a51Var);
        RecyclerView recyclerView = this.M0;
        if (recyclerView != null) {
            recyclerView.m1(this.N0.W());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(List list) {
        this.N0.S(list);
        a51 o = this.O0.o(this.P0, list);
        if (o != null) {
            this.O0.r(o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        o2();
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.h;
    }

    @Override // defpackage.cg
    public String J2() {
        return g51.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        d3();
        e3();
    }

    public g51 i3(String str) {
        this.P0 = str;
        return this;
    }

    public g51 j3(sx0 sx0Var) {
        this.Q0 = sx0Var;
        return this;
    }
}
