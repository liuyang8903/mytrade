package net.metaquotes.metatrader4.ui.accounts;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ao2;
import defpackage.c71;
import defpackage.ml1;
import defpackage.qy1;
import defpackage.vm1;
import defpackage.wf0;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.accounts.s;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class s extends c71 {
    private qy1 e;
    private qy1 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends c {
        public a(View view) {
            super(view);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void w(String str);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends RecyclerView.d0 {
        private final TextView u;
        private final TextView v;
        private final ImageView w;
        private final View x;
        private final View y;

        public c(View view) {
            super(view);
            this.u = (TextView) view.findViewById(R.id.server_name);
            this.v = (TextView) view.findViewById(R.id.server_title);
            this.w = (ImageView) view.findViewById(R.id.icon);
            this.x = view.findViewById(R.id.info);
            this.y = view.findViewById(R.id.divider);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(ao2 ao2Var, View view) {
        qy1 qy1Var = this.f;
        if (qy1Var != null) {
            qy1Var.b(ao2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(ao2 ao2Var, View view) {
        qy1 qy1Var = this.e;
        if (qy1Var != null) {
            qy1Var.b(ao2Var);
        }
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return i == 1 ? R.layout.record_server : R.layout.record_servers_disclaimer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean I(ao2 ao2Var, ao2 ao2Var2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public boolean J(ao2 ao2Var, ao2 ao2Var2) {
        return ao2Var.a().equals(ao2Var2.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void P(c cVar, final ao2 ao2Var) {
        if (cVar.u != null) {
            cVar.u.setText(ao2Var.c());
        }
        if (cVar.v != null) {
            cVar.v.setText(ao2Var.a());
        }
        if (cVar.w != null) {
            Bitmap D = vm1.D(ao2Var.b(), false);
            if (D != null) {
                cVar.w.setImageBitmap(D);
            } else {
                cVar.w.setImageResource(R.drawable.ic_server_default);
            }
        }
        if (cVar.y != null) {
            Resources resources = cVar.y.getResources();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) ml1.c(1.0f, resources));
            if (cVar.o() + 1 != a()) {
                layoutParams.setMargins((int) ml1.c(56.0f, resources), 0, 0, 0);
            }
            cVar.y.setLayoutParams(layoutParams);
        }
        if (cVar.x != null) {
            cVar.x.setVisibility(ao2Var.c().equals("MQDev-Pokemon") ? 8 : 0);
            cVar.x.setOnClickListener(new View.OnClickListener() { // from class: ho2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s.this.X(ao2Var, view);
                }
            });
        }
        cVar.a.setOnClickListener(new View.OnClickListener() { // from class: io2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.this.Y(ao2Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public c R(View view, int i) {
        return i == 2 ? new a(view) : new c(view);
    }

    public void b0(qy1 qy1Var) {
        this.f = qy1Var;
    }

    public void c0(qy1 qy1Var) {
        this.e = qy1Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        return ((ao2) M(i)) instanceof wf0 ? 2 : 1;
    }
}
