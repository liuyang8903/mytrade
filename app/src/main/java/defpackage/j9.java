package defpackage;

import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.j9;
import java.util.Objects;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class j9 extends m21 {
    private final pz2 e;
    private final d2 f;
    private final df0 g;
    private pq1 h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a extends RecyclerView.d0 {
        private final ImageView u;
        private final TextView v;
        private final ProgressBar w;

        public a(View view) {
            super(view);
            this.u = (ImageView) view.findViewById(c12.c3);
            this.v = (TextView) view.findViewById(c12.N0);
            this.w = (ProgressBar) view.findViewById(c12.b2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void R(MessageAttachment messageAttachment, View view) {
            BitmapDrawable c = j9.this.e.c(Long.valueOf(messageAttachment.getId()));
            if (c == null) {
                if (messageAttachment.isImage()) {
                    j9.this.e.g(messageAttachment);
                    this.v.setVisibility(8);
                    this.w.setVisibility(0);
                    return;
                }
                return;
            }
            this.w.setVisibility(8);
            this.v.setVisibility(8);
            this.u.setImageBitmap(c.getBitmap());
            if (j9.this.h != null) {
                j9.this.h.b(messageAttachment);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean S(MessageAttachment messageAttachment, View view) {
            if (j9.this.h != null) {
                j9.this.h.a(messageAttachment);
            }
            return j9.this.h != null;
        }

        public void Q(final MessageAttachment messageAttachment) {
            Bitmap bitmap;
            RenderEffect createBlurEffect;
            this.w.setVisibility(8);
            dg1 miniature = messageAttachment.getMiniature();
            if (miniature == null) {
                return;
            }
            Bitmap fullImage = messageAttachment.getFullImage();
            boolean z = fullImage != null && messageAttachment.isImage();
            if (z) {
                bitmap = fullImage;
            } else {
                bitmap = miniature.b;
                if (bitmap == null) {
                    bitmap = null;
                }
            }
            if (!z && !j9.this.g.a() && bitmap != null && miniature.d > 300) {
                bitmap = ed.a(bitmap, 300, miniature.e);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                createBlurEffect = RenderEffect.createBlurEffect(15.0f, 15.0f, Shader.TileMode.MIRROR);
                this.u.setRenderEffect(fullImage == null ? createBlurEffect : null);
            }
            this.u.setImageBitmap(bitmap);
            this.v.setVisibility(z ? 8 : 0);
            if (!z) {
                this.v.setText(Formatter.formatShortFileSize(this.a.getContext(), messageAttachment.getFileSize()));
            }
            if (!z && j9.this.g.a()) {
                j9.this.e.g(messageAttachment);
                this.v.setVisibility(8);
            }
            this.a.setOnClickListener(new View.OnClickListener() { // from class: h9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j9.a.this.R(messageAttachment, view);
                }
            });
            this.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: i9
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean S;
                    S = j9.a.this.S(messageAttachment, view);
                    return S;
                }
            });
        }
    }

    public j9(d2 d2Var, df0 df0Var, pz2 pz2Var) {
        this.f = d2Var;
        this.g = df0Var;
        this.e = pz2Var;
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.Q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && Objects.equals(messageAttachment.getFullImage(), messageAttachment2.getFullImage()) && Objects.equals(messageAttachment.getMiniature(), messageAttachment2.getMiniature()) && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, MessageAttachment messageAttachment) {
        aVar.Q(messageAttachment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public j9 a0(pq1 pq1Var) {
        this.h = pq1Var;
        return this;
    }
}
