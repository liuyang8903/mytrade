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
import net.metaquotes.channels.d2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class me extends q {
    private final d2 e;
    private sx0 f;
    private dx0 g;
    private LinearLayout h;
    private TextView i;
    private TextView j;
    private ImageView k;

    public me(Context context, View view, d2 d2Var) {
        super(context, view);
        this.e = d2Var;
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A(View view) {
        dx0 dx0Var = this.g;
        if (dx0Var != null) {
            dx0Var.a();
        }
        return this.g != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(EnrichMessageTag enrichMessageTag, View view) {
        sx0 sx0Var = this.f;
        if (sx0Var != null) {
            sx0Var.a(enrichMessageTag.getUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(final Bitmap bitmap) {
        this.h.post(new Runnable() { // from class: le
            @Override // java.lang.Runnable
            public final void run() {
                me.this.C(bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void C(Bitmap bitmap) {
        if (bitmap == null) {
            this.k.setImageResource(u02.d);
            return;
        }
        boolean z = bitmap.getWidth() < 150 && bitmap.getHeight() < 150;
        this.k.setAdjustViewBounds(!z);
        this.k.setScaleType(z ? ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY);
        this.k.setImageBitmap(bitmap);
    }

    private void F(EnrichMessageTag enrichMessageTag) {
        uo2.c(this.i, enrichMessageTag.getTitle());
        uo2.c(this.j, enrichMessageTag.getDescription());
        ChatLinks.l(this.j);
    }

    private Bitmap x(ni0 ni0Var) {
        int d;
        if (ni0Var != null && ni0Var.b() > 0 && ni0Var.c() > 0) {
            Bitmap createBitmap = Bitmap.createBitmap(ni0Var.c(), ni0Var.b(), Bitmap.Config.ARGB_8888);
            if (createBitmap.getWidth() <= 0 || createBitmap.getHeight() <= 0 || (d = (int) pf1.d()) <= 0) {
                return null;
            }
            if (createBitmap.getWidth() * 2 > d) {
                createBitmap = ed.b(createBitmap, d, createBitmap.getHeight());
            }
            new Canvas(createBitmap).drawColor(c70.c(this.a, j02.f));
            return createBitmap;
        }
        return null;
    }

    private void y() {
        this.h = (LinearLayout) b(c12.g1);
        this.i = (TextView) b(c12.k1);
        this.j = (TextView) b(c12.j1);
        this.k = (ImageView) b(c12.i1);
        this.d.setOnLongClickListener(new View.OnLongClickListener() { // from class: he
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean z;
                z = me.this.z(view);
                return z;
            }
        });
        this.j.setOnLongClickListener(new View.OnLongClickListener() { // from class: ie
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean A;
                A = me.this.A(view);
                return A;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z(View view) {
        dx0 dx0Var = this.g;
        if (dx0Var != null) {
            dx0Var.a();
        }
        return this.g != null;
    }

    public me G(dx0 dx0Var) {
        this.g = dx0Var;
        return this;
    }

    public me H(sx0 sx0Var) {
        this.f = sx0Var;
        return this;
    }

    public void I(long j, final EnrichMessageTag enrichMessageTag, Bitmap bitmap) {
        F(enrichMessageTag);
        this.h.setVisibility(0);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: je
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                me.this.B(enrichMessageTag, view);
            }
        });
        ni0 preview = enrichMessageTag.getPreview();
        this.k.setVisibility(preview == null ? 8 : 0);
        if (preview != null) {
            if (bitmap != null) {
                C(bitmap);
            } else {
                C(x(preview));
                this.e.g0(j, preview.a(), new f52() { // from class: ke
                    @Override // defpackage.f52
                    public final void a(Object obj) {
                        me.this.D((Bitmap) obj);
                    }

                    @Override // defpackage.f52
                    public /* synthetic */ void b(Exception exc) {
                        d52.a(this, exc);
                    }
                });
            }
        }
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.g1;
    }
}
