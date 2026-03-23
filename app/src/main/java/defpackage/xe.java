package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import defpackage.r42;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.d2;
import net.metaquotes.channels.q;
import net.metaquotes.channels.w;
import net.metaquotes.channels.x;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xe extends q {
    private int e;
    private final d2 f;
    private final NotificationsBase g;
    private final uq h;
    private final sb i;
    private z j;
    private EditText k;
    private ViewGroup l;
    private TabLayout m;
    private ProgressBar n;
    private View o;
    private View p;
    private ImageView q;
    private String r;
    private boolean s;
    private pq1 t;
    private final xw2 u;
    private final pq1 v;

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
        public void b(w wVar) {
            if (wVar instanceof w.a) {
                w.a aVar = (w.a) wVar;
                ChatDialog d = aVar.d();
                if (aVar.l() == 3) {
                    xe.this.f.W0(d);
                }
                if (xe.this.t != null) {
                    xe.this.t.b(new Pair(wVar, Long.valueOf(d.lastAccess)));
                }
            }
        }
    }

    public xe(Activity activity, Context context, View view, d2 d2Var, NotificationsBase notificationsBase, uq uqVar, sb sbVar) {
        super(activity, context, view);
        this.e = 3;
        this.u = new xw2();
        this.v = new a();
        this.f = d2Var;
        this.g = notificationsBase;
        this.h = uqVar;
        this.i = sbVar;
        A();
    }

    private void A() {
        F();
        E();
        D();
        C();
        B();
    }

    private void B() {
        this.o = b(c12.f1);
    }

    private void C() {
        this.n = (ProgressBar) b(c12.H3);
    }

    private void D() {
        RecyclerView recyclerView = (RecyclerView) b(c12.t3);
        z zVar = new z(this.f, this.g);
        this.j = zVar;
        zVar.i0();
        this.j.h0();
        this.j.p0(this.v);
        recyclerView.setAdapter(this.j);
        recyclerView.setItemAnimator(null);
    }

    private void E() {
        ImageView imageView = (ImageView) b(c12.F3);
        this.q = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ue
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xe.this.G(view);
            }
        });
        EditText editText = (EditText) b(c12.V0);
        this.k = editText;
        editText.addTextChangedListener(new px0() { // from class: ve
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                xe.this.H(str);
            }
        });
        this.l = (ViewGroup) b(c12.W0);
    }

    private void F() {
        TabLayout tabLayout = (TabLayout) b(c12.d4);
        this.m = tabLayout;
        tabLayout.h(new nx0() { // from class: se
            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void a(TabLayout.g gVar) {
                mx0.a(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void b(TabLayout.g gVar) {
                mx0.b(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void c(TabLayout.g gVar) {
                mx0.c(this, gVar);
            }

            @Override // defpackage.nx0
            public final void d(TabLayout.g gVar) {
                xe.this.I(gVar);
            }
        });
        this.p = b(c12.L3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        this.k.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        p(this.q, !TextUtils.isEmpty(str));
        P(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(TabLayout.g gVar) {
        this.e = gVar.g() == 0 ? 3 : gVar.g() == 1 ? 2 : 1;
        P(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(r42 r42Var) {
        ProgressBar progressBar = this.n;
        r42.a f = r42Var.f();
        r42.a aVar = r42.a.LOADING;
        p(progressBar, f == aVar);
        if (r42Var.f() == aVar) {
            h(this.o);
            this.j.K();
        } else if (r42Var.f() == r42.a.SUCCESS) {
            this.j.S(new x().a((List) r42Var.d(), this.f, this.i, this.a.getResources()));
            p(this.o, ((List) r42Var.d()).isEmpty());
        } else if (r42Var.f() == r42.a.ERROR) {
            o(this.o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(String str) {
        this.h.c(str, this.e, this.s, new sx0() { // from class: we
            @Override // defpackage.sx0
            public final void a(Object obj) {
                xe.this.J((r42) obj);
            }
        });
    }

    public void K() {
        this.s = true;
    }

    public void L(pq1 pq1Var) {
        this.t = pq1Var;
    }

    public void M(int i) {
        this.e = i;
    }

    public void N(boolean z) {
        super.q(z);
        if (z) {
            o5.D(this.d, 200, 150);
            if (k(this.l)) {
                this.k.requestFocus();
            }
        } else {
            xy2.c(this.b.getWindow(), this.k);
            this.k.clearFocus();
            this.r = null;
        }
        this.k.getText().clear();
    }

    public void O() {
        o(this.l);
    }

    public void P(String str) {
        this.r = str;
        this.d.removeCallbacks(this.u);
        this.j.K();
        h(this.o);
        boolean z = TextUtils.isEmpty(str) || str.length() < 3;
        p(this.n, !z);
        if (z) {
            return;
        }
        this.u.b(str).a(new sx0() { // from class: te
            @Override // defpackage.sx0
            public final void a(Object obj) {
                xe.this.Q((String) obj);
            }
        });
        this.d.postDelayed(this.u, 300L);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.K0;
    }

    public void z() {
        i(this.m, this.p);
    }
}
