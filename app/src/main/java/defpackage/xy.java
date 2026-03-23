package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.xy;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xy extends m21 {
    private final d2 e;
    private sx0 f;
    private sx0 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a extends c {
        private TextView x;

        public a(View view) {
            super(view);
            this.x = (TextView) view.findViewById(c12.l4);
        }

        @Override // xy.c
        public void P(qi0 qi0Var) {
            this.x.setText(this.a.getContext().getString(x12.R, String.valueOf(qi0Var.c())));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class b extends c {
        private TextView x;

        public b(View view) {
            super(view);
            this.x = (TextView) view.findViewById(c12.l4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(qi0 qi0Var, View view) {
            if (xy.this.g != null) {
                xy.this.g.a(qi0Var.b());
            }
        }

        @Override // xy.c
        public void P(final qi0 qi0Var) {
            int c = qi0Var.c();
            this.x.setText(String.format(Locale.getDefault(), "%s (%d)", this.a.getResources().getString(ty.d(qi0Var.b())), Integer.valueOf(c)));
            this.a.setOnClickListener(new View.OnClickListener() { // from class: yy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xy.b.this.Q(qi0Var, view);
                }
            });
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class c extends RecyclerView.d0 {
        private AppCompatTextView u;
        private ImageView v;

        public c(View view) {
            super(view);
            this.u = (AppCompatTextView) view.findViewById(c12.C4);
            this.v = (ImageView) view.findViewById(c12.m);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(qi0 qi0Var, View view) {
            if (xy.this.f != null) {
                xy.this.f.a(qi0Var);
            }
        }

        public void P(final qi0 qi0Var) {
            this.u.setText(qi0Var.name);
            nm.c(qi0Var).c(this.v).e();
            this.a.setOnClickListener(new View.OnClickListener() { // from class: zy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xy.c.this.Q(qi0Var, view);
                }
            });
        }
    }

    public xy(d2 d2Var) {
        this.e = d2Var;
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return i != 1 ? i != 3 ? p12.G : p12.F : p12.H;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean I(qi0 qi0Var, qi0 qi0Var2) {
        return Objects.equals(qi0Var.avatar, qi0Var2.avatar) && Objects.equals(qi0Var.login, qi0Var2.login) && Objects.equals(qi0Var.name, qi0Var2.name) && Objects.equals(qi0Var.b(), qi0Var2.b()) && Integer.valueOf(qi0Var.c()).equals(Integer.valueOf(qi0Var2.c())) && Arrays.equals(qi0Var.a(), qi0Var2.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public boolean J(qi0 qi0Var, qi0 qi0Var2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void P(c cVar, qi0 qi0Var) {
        cVar.P(qi0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public c R(View view, int i) {
        return i == 1 ? new b(view) : i == 3 ? new a(view) : new c(view);
    }

    public xy Z(sx0 sx0Var) {
        this.g = sx0Var;
        return this;
    }

    public xy a0(sx0 sx0Var) {
        this.f = sx0Var;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        return ((qi0) M(i)).d();
    }
}
