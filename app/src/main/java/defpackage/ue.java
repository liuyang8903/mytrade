package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.metaquotes.channels.ChatLinks;
import net.metaquotes.channels.EnrichMessageTag;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ue extends q {
    private final e2 e;
    private e21 f;
    private p11 g;
    private LinearLayout h;
    private TextView i;
    private TextView j;
    private ImageView k;

    public ue(Context context, View view, e2 e2Var) {
        super(context, view);
        this.e = e2Var;
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A(View view) {
        p11 p11Var = this.g;
        if (p11Var != null) {
            p11Var.a();
        }
        return this.g != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(EnrichMessageTag enrichMessageTag, View view) {
        e21 e21Var = this.f;
        if (e21Var != null) {
            e21Var.a(enrichMessageTag.getUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(final Bitmap bitmap) {
        this.h.post(new Runnable() { // from class: te
            @Override // java.lang.Runnable
            public final void run() {
                ue.this.C(bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void C(Bitmap bitmap) {
        if (bitmap == null) {
            this.k.setImageResource(ea2.c);
            return;
        }
        boolean z = bitmap.getWidth() < 150 && bitmap.getHeight() < 150;
        this.k.setAdjustViewBounds(!z);
        this.k.setScaleType(z ? ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY);
        this.k.setImageBitmap(bitmap);
    }

    private void F(EnrichMessageTag enrichMessageTag) {
        w03.c(this.i, enrichMessageTag.getTitle());
        w03.c(this.j, enrichMessageTag.getDescription());
        ChatLinks.l(this.j);
    }

    private Bitmap x(al0 al0Var) {
        int d;
        if (al0Var != null && al0Var.b() > 0 && al0Var.c() > 0) {
            Bitmap createBitmap = Bitmap.createBitmap(al0Var.c(), al0Var.b(), Bitmap.Config.ARGB_8888);
            if (createBitmap.getWidth() <= 0 || createBitmap.getHeight() <= 0 || (d = (int) nl1.d()) <= 0) {
                return null;
            }
            if (createBitmap.getWidth() * 2 > d) {
                createBitmap = md.b(createBitmap, d, createBitmap.getHeight());
            }
            new Canvas(createBitmap).drawColor(i80.c(this.a, t92.f));
            return createBitmap;
        }
        return null;
    }

    private void y() {
        this.h = (LinearLayout) b(ma2.b1);
        this.i = (TextView) b(ma2.f1);
        this.j = (TextView) b(ma2.e1);
        this.k = (ImageView) b(ma2.d1);
        this.d.setOnLongClickListener(new View.OnLongClickListener() { // from class: pe
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean z;
                z = ue.this.z(view);
                return z;
            }
        });
        this.j.setOnLongClickListener(new View.OnLongClickListener() { // from class: qe
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean A;
                A = ue.this.A(view);
                return A;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z(View view) {
        p11 p11Var = this.g;
        if (p11Var != null) {
            p11Var.a();
        }
        return this.g != null;
    }

    public ue G(p11 p11Var) {
        this.g = p11Var;
        return this;
    }

    public ue H(e21 e21Var) {
        this.f = e21Var;
        return this;
    }

    public void I(long j, final EnrichMessageTag enrichMessageTag, Bitmap bitmap) {
        F(enrichMessageTag);
        this.h.setVisibility(0);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: re
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ue.this.B(enrichMessageTag, view);
            }
        });
        al0 preview = enrichMessageTag.getPreview();
        this.k.setVisibility(preview == null ? 8 : 0);
        if (preview != null) {
            if (bitmap != null) {
                C(bitmap);
            } else {
                C(x(preview));
                this.e.g0(j, preview.a(), new af2() { // from class: se
                    @Override // defpackage.af2
                    public final void a(Object obj) {
                        ue.this.D((Bitmap) obj);
                    }

                    @Override // defpackage.af2
                    public /* synthetic */ void b(Exception exc) {
                        ye2.a(this, exc);
                    }
                });
            }
        }
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.b1;
    }
}
