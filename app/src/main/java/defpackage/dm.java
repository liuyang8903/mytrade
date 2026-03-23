package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dm;
import defpackage.qi0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.d2;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class dm extends wv0 {
    d2 M0;
    private a1 N0;
    private ChatDialog O0;
    private TextView P0;
    private TextView Q0;
    private EditText R0;
    private ImageView S0;
    private TextView T0;
    private RecyclerView U0;
    private b V0;
    private Button W0;
    private View X0;
    private View Y0;
    private long Z0;
    private sx0 b1;
    private dx0 c1;
    private List f1;
    private qi0.a a1 = qi0.a.ADMIN;
    private Runnable d1 = new Runnable() { // from class: vl
        @Override // java.lang.Runnable
        public final void run() {
            dm.this.B3();
        }
    };
    private Runnable e1 = new Runnable() { // from class: wl
        @Override // java.lang.Runnable
        public final void run() {
            dm.this.q3();
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.a.values().length];
            a = iArr;
            try {
                iArr[v.a.USERS_LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v.a.USERS_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[v.a.USERS_TO_ADD_COUNT_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[v.a.SEARCH_USERS_LOADED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[v.a.INVITE_FAIL_BANNED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[v.a.INVITE_TO_GROUP_FAIL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[v.a.INVITE_TO_CHANNEL_FAIL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[v.a.CREATE_CHAT_BANNED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[v.a.LOADING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[v.a.ACCESS_SET_BANNED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends m21 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public class a extends RecyclerView.d0 {
            private TextView u;
            private ImageView v;
            private CheckBox w;

            public a(View view) {
                super(view);
                this.u = (TextView) view.findViewById(c12.F2);
                this.v = (ImageView) view.findViewById(c12.D1);
                this.w = (CheckBox) view.findViewById(c12.m0);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void Q(qi0 qi0Var, View view) {
                if (this.w.isChecked()) {
                    dm.this.N0.q(qi0Var);
                } else {
                    dm.this.N0.H(qi0Var);
                }
                dm.this.C3();
            }

            public void P(final qi0 qi0Var) {
                this.u.setText(String.format(Locale.getDefault(), "%s (%s)", qi0Var.name, qi0Var.login));
                nm.c(qi0Var).c(this.v).e();
                this.w.setChecked(dm.this.N0.t(qi0Var));
                this.w.setOnClickListener(new View.OnClickListener() { // from class: em
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        dm.b.a.this.Q(qi0Var, view);
                    }
                });
            }
        }

        @Override // defpackage.m21
        protected int O(int i) {
            return p12.D;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public boolean I(qi0 qi0Var, qi0 qi0Var2) {
            return Objects.equals(qi0Var, qi0Var2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public boolean J(qi0 qi0Var, qi0 qi0Var2) {
            return qi0Var.id == qi0Var2.id;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public void P(a aVar, qi0 qi0Var) {
            aVar.P(qi0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public a R(View view, int i) {
            return new a(view);
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B3() {
        String obj = this.R0.getText().toString();
        if (obj.length() >= 3) {
            this.N0.J(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C3() {
        this.T0.setText(String.format(Locale.getDefault(), o0(x12.z0), String.valueOf(this.N0.x().size())));
    }

    public static /* synthetic */ void Y2(DialogInterface dialogInterface) {
        if (dialogInterface instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) dialogInterface).r().L0(false);
        }
    }

    private boolean i3() {
        ChatDialog J = this.M0.J(this.Z0);
        this.O0 = J;
        if (J != null) {
            return true;
        }
        n2();
        return false;
    }

    private void j3() {
        this.N0 = (a1) new f0(this).b(a1.class);
        E().a(this.N0);
        this.N0.z().j(t0(), new yp1() { // from class: xl
            @Override // defpackage.yp1
            public final void d(Object obj) {
                dm.this.l3((v) obj);
            }
        });
        this.N0.K(this.Z0).L(this.a1);
        List list = this.f1;
        if (list != null) {
            this.N0.M(list);
        }
    }

    private void k3() {
        G2(c12.C).setOnClickListener(new View.OnClickListener() { // from class: zl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dm.this.m3(view);
            }
        });
        TextView textView = (TextView) G2(c12.k4);
        this.P0 = textView;
        textView.setText(ty.d(this.a1));
        this.Q0 = (TextView) G2(c12.D4);
        EditText editText = (EditText) G2(c12.V0);
        this.R0 = editText;
        editText.addTextChangedListener(new px0() { // from class: am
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
                dm.this.n3(str);
            }
        });
        ImageView imageView = (ImageView) G2(c12.J1);
        this.S0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: bm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dm.this.o3(view);
            }
        });
        this.Y0 = G2(c12.c2);
        this.T0 = (TextView) G2(c12.n4);
        RecyclerView recyclerView = (RecyclerView) G2(c12.u3);
        this.U0 = recyclerView;
        recyclerView.setItemAnimator(null);
        b bVar = new b();
        this.V0 = bVar;
        this.U0.setAdapter(bVar);
        this.X0 = G2(c12.b2);
        Button button = (Button) G2(c12.D3);
        this.W0 = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: cm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dm.this.p3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3(v vVar) {
        switch (a.a[vVar.a.ordinal()]) {
            case 1:
                u3((List) vVar.b, true);
                break;
            case 2:
                u3((List) vVar.b, false);
                break;
            case 3:
                s3(((Boolean) vVar.b).booleanValue());
                break;
            case 4:
                t3((List) vVar.b);
                break;
            case 5:
                P2(x12.k);
                break;
            case 6:
                Q2(x12.A, (String) vVar.b);
                break;
            case 7:
                Q2(x12.p, (String) vVar.b);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n3(String str) {
        T2(this.Y0, str.length() >= 3);
        T2(this.S0, !TextUtils.isEmpty(str));
        S2(this.W0);
        this.R0.removeCallbacks(this.d1);
        this.R0.postDelayed(this.d1, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o3(View view) {
        this.R0.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        v3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q3() {
        dx0 dx0Var = this.c1;
        if (dx0Var != null) {
            dx0Var.a();
        }
        n2();
    }

    private void r3() {
        this.N0.D();
    }

    private void s3(boolean z) {
        this.W0.setEnabled(!z);
    }

    private void t3(List list) {
        if (this.f1 != null) {
            ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                qi0 qi0Var = (qi0) listIterator.next();
                for (qi0 qi0Var2 : this.f1) {
                    if (qi0Var.b() != qi0Var2.b() && qi0Var.id == qi0Var2.id) {
                        listIterator.remove();
                    }
                }
            }
        }
        K2(this.Y0);
        this.V0.S(list);
        this.U0.m1(0);
    }

    private void u3(List list, boolean z) {
        if (z) {
            this.N0.w(list, this.a1);
        }
        o5.m(this.Q0, 100);
        uo2.c(this.Q0, this.N0.y(list));
        C3();
        K2(this.Y0);
    }

    private void v3() {
        if (this.Z0 != -1 || this.b1 == null) {
            S2(this.X0);
            K2(this.W0);
            this.N0.I();
            S1().postDelayed(this.e1, 2000L);
            return;
        }
        List E = this.N0.E();
        Iterator it = E.iterator();
        while (it.hasNext()) {
            ((qi0) it.next()).f(this.a1);
        }
        ArrayList arrayList = new ArrayList(this.f1);
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            qi0 qi0Var = (qi0) listIterator.next();
            if (qi0Var.d() == 2 && qi0Var.b() == this.a1) {
                listIterator.remove();
            }
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            qi0 qi0Var2 = (qi0) arrayList.get(i3);
            if (qi0Var2.d() == 1 && qi0Var2.b() == this.a1) {
                i2 = i3;
            }
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            qi0 qi0Var3 = (qi0) obj;
            if (qi0Var3.d() == 1) {
                if (qi0Var3.b() == qi0.a.ADMIN) {
                    qi0Var3.g(0);
                } else if (qi0Var3.b() == qi0.a.MODERATOR) {
                    qi0Var3.g(0);
                } else if (qi0Var3.b() == qi0.a.WRITER) {
                    qi0Var3.g(0);
                } else {
                    qi0Var3.g(0);
                }
            }
        }
        arrayList.addAll(i2 + 1, E);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            qi0 qi0Var4 = (qi0) arrayList.get(i9);
            if (qi0Var4.d() == 2) {
                if (qi0Var4.b() == qi0.a.ADMIN) {
                    i5++;
                } else if (qi0Var4.b() == qi0.a.MODERATOR) {
                    i6++;
                } else if (qi0Var4.b() == qi0.a.WRITER) {
                    i8++;
                } else {
                    i7++;
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            qi0 qi0Var5 = (qi0) obj2;
            if (qi0Var5.d() == 1) {
                if (qi0Var5.b() == qi0.a.ADMIN) {
                    qi0Var5.g(i5);
                } else if (qi0Var5.b() == qi0.a.MODERATOR) {
                    qi0Var5.g(i6);
                } else if (qi0Var5.b() == qi0.a.WRITER) {
                    qi0Var5.g(i8);
                } else {
                    qi0Var5.g(i7);
                }
            }
        }
        sx0 sx0Var = this.b1;
        if (sx0Var != null) {
            sx0Var.a(arrayList);
        }
        n2();
    }

    public dm A3(qi0.a aVar) {
        this.a1 = aVar;
        return this;
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.a;
    }

    @Override // defpackage.cg
    public String J2() {
        return dm.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        k3();
        j3();
        if (this.Z0 != -1) {
            i3();
            r3();
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        EditText editText = this.R0;
        if (editText != null) {
            editText.removeCallbacks(this.d1);
        }
    }

    @Override // defpackage.cg, com.google.android.material.bottomsheet.b, defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        s2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: yl
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                dm.Y2(dialogInterface);
            }
        });
        return s2;
    }

    public dm w3(sx0 sx0Var) {
        this.b1 = sx0Var;
        return this;
    }

    public dm x3(long j) {
        this.Z0 = j;
        return this;
    }

    public dm y3(dx0 dx0Var) {
        this.c1 = dx0Var;
        return this;
    }

    public dm z3(List list) {
        this.f1 = list;
        return this;
    }
}
