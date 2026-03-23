package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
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
import java.util.regex.Pattern;
import net.metaquotes.channels.d2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pd extends q implements jx0 {
    private static final Pattern v = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    private d2 e;
    private kt2 f;
    private dz g;
    private RecyclerView h;
    private xy i;
    private ViewGroup j;
    private ImageView k;
    private EditText l;
    private EditText m;
    private EditText n;
    private EditText o;
    private SwitchCompat p;
    private View q;
    private dx0 r;
    private Runnable s;
    private TextView t;
    private Locale u;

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

    public pd(Context context, Activity activity, View view, d2 d2Var, kt2 kt2Var, dz dzVar) {
        super(activity, context, view);
        this.s = new Runnable() { // from class: fd
            @Override // java.lang.Runnable
            public final void run() {
                pd.this.M();
            }
        };
        this.u = null;
        this.e = d2Var;
        this.f = kt2Var;
        this.g = dzVar;
        E();
    }

    private Bitmap C() {
        if (this.k.getDrawable() instanceof fb) {
            return ((fb) this.k.getDrawable()).a();
        }
        return null;
    }

    private String D(Locale locale) {
        if (locale == null) {
            locale = this.f.getDefault();
        }
        return this.f.getDisplayName(locale);
    }

    private void E() {
        G();
        Q();
    }

    private void F() {
        RecyclerView recyclerView = (RecyclerView) b(c12.o3);
        this.h = recyclerView;
        recyclerView.setItemAnimator(null);
        xy Z = new xy(this.e).Z(new sx0() { // from class: ld
            @Override // defpackage.sx0
            public final void a(Object obj) {
                pd.this.W((qi0.a) obj);
            }
        });
        this.i = Z;
        this.h.setAdapter(Z);
    }

    private void G() {
        this.k = (ImageView) b(c12.m);
        this.l = (EditText) b(c12.X0);
        this.m = (EditText) b(c12.S0);
        this.n = (EditText) b(c12.U0);
        this.j = (ViewGroup) b(c12.L1);
        this.o = (EditText) b(c12.T0);
        this.p = (SwitchCompat) b(c12.Z3);
        this.q = b(c12.F);
        TextView textView = (TextView) b(c12.D0);
        this.t = textView;
        textView.setText(D(this.u));
        this.l.addTextChangedListener(new px0() { // from class: gd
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
                pd.this.H(str);
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: hd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pd.this.I(view);
            }
        });
        this.p.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: id
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                pd.this.J(compoundButton, z);
            }
        });
        this.t.setOnClickListener(new View.OnClickListener() { // from class: jd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pd.this.K(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: kd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pd.this.L(view);
            }
        });
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        this.l.removeCallbacks(this.s);
        this.l.postDelayed(this.s, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(CompoundButton compoundButton, boolean z) {
        o5.m(this.j, 200);
        p(this.j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view) {
        Y(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(View view) {
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        if (C() == null) {
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(List list) {
        this.i.S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(DialogInterface dialogInterface, int i) {
        if (i != 0) {
            T();
            return;
        }
        dx0 dx0Var = this.r;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(a51 a51Var) {
        V(a51Var.a());
    }

    private void Q() {
        this.i.S(this.g.c());
    }

    private void R() {
        if (C() != null) {
            X();
            return;
        }
        dx0 dx0Var = this.r;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    private void S() {
        if (b0() && a0()) {
            boolean isChecked = this.p.isChecked();
            String obj = this.l.getText().toString();
            String obj2 = this.m.getText().toString();
            List Z = Z(this.n.getText().toString());
            String obj3 = isChecked ? this.o.getText().toString() : "";
            Bitmap C = C();
            Locale locale = this.u;
            if (locale == null) {
                locale = this.f.getDefault();
            }
            en enVar = new en(obj, obj2, isChecked, Z, obj3, locale);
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
                Object obj4 = arrayList3.get(i);
                i++;
                qi0 qi0Var2 = (qi0) obj4;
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
            this.e.A(enVar, C, arrayList, arrayList2);
        }
    }

    private void T() {
        if (this.l.getText().toString().isEmpty()) {
            this.k.setImageResource(u02.b);
            return;
        }
        String obj = this.l.getText().toString();
        fb fbVar = new fb(this.a, ns2.b(obj), obj, null);
        fbVar.b();
        this.k.setImageDrawable(fbVar);
    }

    private void V(Locale locale) {
        this.u = locale;
        if (this.t == null) {
            return;
        }
        if (locale == null) {
            this.u = this.f.getDefault();
        }
        this.t.setText(D(this.u));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(qi0.a aVar) {
        m(new dm().x3(-1L).A3(aVar).z3(this.i.N()).w3(new sx0() { // from class: od
            @Override // defpackage.sx0
            public final void a(Object obj) {
                pd.this.N((List) obj);
            }
        }));
    }

    private void X() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
        builder.setItems(new CharSequence[]{this.a.getString(x12.P0), this.a.getString(x12.H1)}, new DialogInterface.OnClickListener() { // from class: nd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                pd.this.O(dialogInterface, i);
            }
        });
        builder.show();
    }

    private void Y(Locale locale) {
        m(new g51().i3(locale == null ? null : locale.toString()).j3(new sx0() { // from class: md
            @Override // defpackage.sx0
            public final void a(Object obj) {
                pd.this.P((a51) obj);
            }
        }));
    }

    private List Z(String str) {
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

    private boolean a0() {
        Editable text = this.o.getText();
        boolean z = true;
        if (this.p.isChecked() && !TextUtils.isEmpty(text) && !v.matcher(text).matches()) {
            z = false;
        }
        if (!z) {
            this.o.setError(e(x12.K));
        }
        return z;
    }

    private boolean b0() {
        boolean isEmpty = TextUtils.isEmpty(this.l.getText());
        boolean z = !isEmpty;
        if (isEmpty) {
            this.l.setError(e(x12.g1));
        }
        return z;
    }

    public pd U(dx0 dx0Var) {
        this.r = dx0Var;
        return this;
    }

    @Override // defpackage.jx0
    public void a(Bitmap bitmap) {
        fb fbVar = new fb(this.a, bitmap);
        fbVar.b();
        this.k.setImageDrawable(fbVar);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.X;
    }
}
