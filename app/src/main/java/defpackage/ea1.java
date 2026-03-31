package defpackage;

import android.view.View;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ea1 extends p01 {
    private RecyclerView M0;
    private final aa1 N0 = new aa1();
    private ja1 O0;
    private String P0;
    private e21 Q0;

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
        public void b(y91 y91Var) {
            ea1.this.O0.k(y91Var);
            if (ea1.this.Q0 != null && y91Var != null) {
                ea1.this.Q0.a(y91Var);
            }
            ea1.this.o2();
        }
    }

    private void c3() {
        ja1 ja1Var = (ja1) new f0(this).b(ja1.class);
        this.O0 = ja1Var;
        ja1Var.j().j(this, new zx1() { // from class: ca1
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ea1.this.e3((y91) obj);
            }
        });
        this.O0.i().j(this, new zx1() { // from class: da1
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ea1.this.f3((List) obj);
            }
        });
        this.O0.g();
    }

    private void d3() {
        RecyclerView recyclerView = (RecyclerView) this.G0.findViewById(ma2.U1);
        this.M0 = recyclerView;
        recyclerView.setAdapter(this.N0);
        F2(ma2.A).setOnClickListener(new View.OnClickListener() { // from class: ba1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ea1.this.g3(view);
            }
        });
        this.N0.a0(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e3(y91 y91Var) {
        this.N0.b0(y91Var);
        RecyclerView recyclerView = this.M0;
        if (recyclerView != null) {
            recyclerView.m1(this.N0.W());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(List list) {
        this.N0.S(list);
        y91 h = this.O0.h(this.P0, list);
        if (h != null) {
            this.O0.k(h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        o2();
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.h;
    }

    @Override // defpackage.kg
    public String I2() {
        return ea1.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        c3();
        d3();
    }

    public ea1 h3(String str) {
        this.P0 = str;
        return this;
    }

    public ea1 i3(e21 e21Var) {
        this.Q0 = e21Var;
        return this;
    }
}
