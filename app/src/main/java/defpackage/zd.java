package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.qi0;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.d2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class zd extends q implements jx0 {
    private d2 e;
    private kt2 f;
    private dz g;
    private RecyclerView h;
    private xy i;
    private ImageView j;
    private EditText k;
    private EditText l;
    private EditText m;
    private SwitchCompat n;
    private SwitchCompat o;
    private View p;
    private dx0 q;
    private Runnable r;
    private TextView s;
    private Locale t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qi0.a.values().length];
            a = iArr;
            try {
                iArr[qi0.a.ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[qi0.a.MODERATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[qi0.a.WRITER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public zd(Context context, Activity activity, View view, d2 d2Var, kt2 kt2Var, dz dzVar) {
        super(activity, context, view);
        this.r = new Runnable() { // from class: qd
            @Override // java.lang.Runnable
            public final void run() {
                zd.this.K();
            }
        };
        this.t = null;
        this.e = d2Var;
        this.f = kt2Var;
        this.g = dzVar;
        D();
    }

    private Bitmap B() {
        if (this.j.getDrawable() instanceof fb) {
            return ((fb) this.j.getDrawable()).a();
        }
        return null;
    }

    private String C(Locale locale) {
        if (locale == null) {
            locale = this.f.getDefault();
        }
        return this.f.getDisplayName(locale);
    }

    private void D() {
        F();
        O();
    }

    private void E() {
        RecyclerView recyclerView = (RecyclerView) b(c12.o3);
        this.h = recyclerView;
        recyclerView.setItemAnimator(null);
        xy Z = new xy(this.e).Z(new sx0() { // from class: vd
            @Override // defpackage.sx0
            public final void a(Object obj) {
                zd.this.U((qi0.a) obj);
            }
        });
        this.i = Z;
        this.h.setAdapter(Z);
    }

    private void F() {
        this.j = (ImageView) b(c12.m);
        this.k = (EditText) b(c12.X0);
        this.l = (EditText) b(c12.S0);
        this.m = (EditText) b(c12.U0);
        this.n = (SwitchCompat) b(c12.Z3);
        this.o = (SwitchCompat) b(c12.W3);
        this.p = b(c12.G);
        TextView textView = (TextView) b(c12.D0);
        this.s = textView;
        textView.setText(C(this.t));
        this.k.addTextChangedListener(new px0() { // from class: rd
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
                zd.this.G(str);
            }
        });
        this.j.setOnClickListener(new View.OnClickListener() { // from class: sd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zd.this.H(view);
            }
        });
        this.s.setOnClickListener(new View.OnClickListener() { // from class: td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zd.this.I(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: ud
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zd.this.J(view);
            }
        });
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(String str) {
        this.k.removeCallbacks(this.r);
        this.k.postDelayed(this.r, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(View view) {
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        W(this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        if (B() == null) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(List list) {
        this.i.S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(DialogInterface dialogInterface, int i) {
        if (i != 0) {
            R();
            return;
        }
        dx0 dx0Var = this.q;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(a51 a51Var) {
        T(a51Var.a());
    }

    private void O() {
        this.i.S(this.g.c());
    }

    private void P() {
        if (B() != null) {
            V();
            return;
        }
        dx0 dx0Var = this.q;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    private void Q() {
        if (Y()) {
            boolean isChecked = this.n.isChecked();
            boolean isChecked2 = this.o.isChecked();
            String obj = this.k.getText().toString();
            String obj2 = this.l.getText().toString();
            List X = X(this.m.getText().toString());
            Bitmap B = B();
            if (this.t == null) {
                this.t = this.f.getDefault();
            }
            lt ltVar = new lt(obj, obj2, isChecked, isChecked2, X, this.t);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (qi0 qi0Var : this.i.N()) {
                if (qi0Var.d() == 2) {
                    arrayList3.add(qi0Var);
                }
            }
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList3.get(i);
                i++;
                qi0 qi0Var2 = (qi0) obj3;
                if (qi0Var2.d() == 2) {
                    arrayList.add(Long.valueOf(qi0Var2.id));
                    int i2 = a.a[qi0Var2.b().ordinal()];
                    if (i2 == 1) {
                        arrayList2.add(7L);
                    } else if (i2 == 2) {
                        arrayList2.add(3L);
                    } else if (i2 != 3) {
                        arrayList2.add(0L);
                    } else {
                        arrayList2.add(1L);
                    }
                }
            }
            this.e.B(ltVar, B, arrayList, arrayList2);
        }
    }

    private void R() {
        if (this.k.getText().toString().isEmpty()) {
            this.j.setImageResource(u02.b);
            return;
        }
        String obj = this.k.getText().toString();
        fb fbVar = new fb(this.a, ns2.b(obj), obj, null);
        fbVar.b();
        this.j.setImageDrawable(fbVar);
    }

    private void T(Locale locale) {
        this.t = locale;
        if (this.s == null) {
            return;
        }
        if (locale == null) {
            this.t = this.f.getDefault();
        }
        this.s.setText(C(this.t));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(qi0.a aVar) {
        m(new dm().x3(-1L).A3(aVar).z3(this.i.N()).w3(new sx0() { // from class: yd
            @Override // defpackage.sx0
            public final void a(Object obj) {
                zd.this.L((List) obj);
            }
        }));
    }

    private void V() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
        builder.setItems(new CharSequence[]{this.a.getString(x12.P0), this.a.getString(x12.H1)}, new DialogInterface.OnClickListener() { // from class: xd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zd.this.M(dialogInterface, i);
            }
        });
        builder.show();
    }

    private void W(Locale locale) {
        m(new g51().i3(locale == null ? null : locale.toString()).j3(new sx0() { // from class: wd
            @Override // defpackage.sx0
            public final void a(Object obj) {
                zd.this.N((a51) obj);
            }
        }));
    }

    private List X(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != ',') {
                    sb.append(charAt);
                } else if (sb.length() > 0) {
                    try {
                        arrayList.add(URI.create(sb.toString()));
                        sb = new StringBuilder();
                    } catch (Exception unused) {
                        sb = new StringBuilder();
                    }
                }
            }
            if (sb.length() > 0) {
                try {
                    arrayList.add(URI.create(sb.toString()));
                } catch (Exception unused2) {
                }
            }
        }
        return arrayList;
    }

    private boolean Y() {
        boolean isEmpty = TextUtils.isEmpty(this.k.getText());
        boolean z = !isEmpty;
        if (isEmpty) {
            this.k.setError(e(x12.g1));
        }
        return z;
    }

    public zd S(dx0 dx0Var) {
        this.q = dx0Var;
        return this;
    }

    @Override // defpackage.jx0
    public void a(Bitmap bitmap) {
        fb fbVar = new fb(this.a, bitmap);
        fbVar.b();
        this.j.setImageDrawable(fbVar);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.Y;
    }
}
