package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.pz;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pz extends c71 {
    private final e2 e;
    private e21 f;
    private e21 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a extends c {
        private TextView x;

        public a(View view) {
            super(view);
            this.x = (TextView) view.findViewById(ma2.f4);
        }

        @Override // pz.c
        public void P(dl0 dl0Var) {
            this.x.setText(this.a.getContext().getString(hb2.R, String.valueOf(dl0Var.c())));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class b extends c {
        private TextView x;

        public b(View view) {
            super(view);
            this.x = (TextView) view.findViewById(ma2.f4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(dl0 dl0Var, View view) {
            if (pz.this.g != null) {
                pz.this.g.a(dl0Var.b());
            }
        }

        @Override // pz.c
        public void P(final dl0 dl0Var) {
            int c = dl0Var.c();
            this.x.setText(String.format(Locale.getDefault(), "%s (%d)", this.a.getResources().getString(lz.d(dl0Var.b())), Integer.valueOf(c)));
            this.a.setOnClickListener(new View.OnClickListener() { // from class: qz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pz.b.this.Q(dl0Var, view);
                }
            });
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class c extends RecyclerView.d0 {
        private AppCompatTextView u;
        private ImageView v;

        public c(View view) {
            super(view);
            this.u = (AppCompatTextView) view.findViewById(ma2.w4);
            this.v = (ImageView) view.findViewById(ma2.m);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(dl0 dl0Var, View view) {
            if (pz.this.f != null) {
                pz.this.f.a(dl0Var);
            }
        }

        public void P(final dl0 dl0Var) {
            this.u.setText(dl0Var.name);
            fn.c(dl0Var).c(this.v).e();
            this.a.setOnClickListener(new View.OnClickListener() { // from class: rz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pz.c.this.Q(dl0Var, view);
                }
            });
        }
    }

    public pz(e2 e2Var) {
        this.e = e2Var;
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return i != 1 ? i != 3 ? za2.F : za2.E : za2.G;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean I(dl0 dl0Var, dl0 dl0Var2) {
        return Objects.equals(dl0Var.avatar, dl0Var2.avatar) && Objects.equals(dl0Var.login, dl0Var2.login) && Objects.equals(dl0Var.name, dl0Var2.name) && Objects.equals(dl0Var.b(), dl0Var2.b()) && Integer.valueOf(dl0Var.c()).equals(Integer.valueOf(dl0Var2.c())) && Arrays.equals(dl0Var.a(), dl0Var2.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public boolean J(dl0 dl0Var, dl0 dl0Var2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void P(c cVar, dl0 dl0Var) {
        cVar.P(dl0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public c R(View view, int i) {
        return i == 1 ? new b(view) : i == 3 ? new a(view) : new c(view);
    }

    public pz Z(e21 e21Var) {
        this.g = e21Var;
        return this;
    }

    public pz a0(e21 e21Var) {
        this.f = e21Var;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        return ((dl0) M(i)).d();
    }
}
