package net.metaquotes.channels;

import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c71;
import defpackage.ih0;
import defpackage.ma2;
import defpackage.qy1;
import defpackage.za2;
import java.io.File;
import java.util.Objects;
import net.metaquotes.channels.ChatDownloadButtonNew;
import net.metaquotes.channels.c;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c extends c71 {
    private final ih0 e;
    private final e2 f;
    private final DownloadDispatcher g;
    private qy1 h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a extends RecyclerView.d0 {
        private final ChatDownloadButtonNew u;
        private final TextView v;
        private final TextView w;

        public a(View view) {
            super(view);
            this.u = (ChatDownloadButtonNew) view.findViewById(ma2.I0);
            this.v = (TextView) view.findViewById(ma2.j1);
            this.w = (TextView) view.findViewById(ma2.k1);
        }

        private void R(MessageAttachment messageAttachment) {
            if (messageAttachment == null || messageAttachment.isError() || messageAttachment.isPending()) {
                return;
            }
            if (c.this.g.i(messageAttachment.getId()) >= 0) {
                c.this.f.u(messageAttachment.getId());
                return;
            }
            File b = c.this.e.b(messageAttachment);
            if (b != null) {
                c.this.f.S(messageAttachment.getId(), messageAttachment.getFileSize(), b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void S(boolean z, MessageAttachment messageAttachment, View view) {
            if (!z) {
                U(messageAttachment);
            } else if (c.this.h != null) {
                c.this.h.b(messageAttachment);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean T(MessageAttachment messageAttachment, View view) {
            if (c.this.h != null) {
                c.this.h.a(messageAttachment);
            }
            return c.this.h != null;
        }

        private void U(MessageAttachment messageAttachment) {
            if (messageAttachment != null) {
                if (messageAttachment.getId() > 0) {
                    R(messageAttachment);
                } else {
                    c.this.f.u(messageAttachment.getId());
                }
            }
        }

        private void V(final MessageAttachment messageAttachment) {
            this.u.setState(ChatDownloadButtonNew.a.d());
            int fileState = messageAttachment.getFileState();
            final boolean c = c.this.e.c(messageAttachment.getFile(), messageAttachment.getFileSize());
            if (c) {
                this.u.setState(ChatDownloadButtonNew.a.c());
            } else if (fileState >= 0) {
                this.u.setState(ChatDownloadButtonNew.a.e((int) ((fileState / messageAttachment.getFileSize()) * 100.0f)));
            }
            String formatShortFileSize = Formatter.formatShortFileSize(this.a.getContext(), messageAttachment.getFileSize());
            if (messageAttachment.isPending() || fileState >= 0) {
                formatShortFileSize = Formatter.formatShortFileSize(this.a.getContext(), Math.max(fileState, 0)) + " / " + formatShortFileSize;
            }
            this.w.setText(formatShortFileSize);
            this.a.setOnClickListener(new View.OnClickListener() { // from class: a9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.a.this.S(c, messageAttachment, view);
                }
            });
            this.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: b9
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean T;
                    T = c.a.this.T(messageAttachment, view);
                    return T;
                }
            });
        }

        public void Q(MessageAttachment messageAttachment) {
            this.v.setText(messageAttachment.getFileName());
            V(messageAttachment);
        }
    }

    public c(e2 e2Var, ih0 ih0Var, DownloadDispatcher downloadDispatcher) {
        this.f = e2Var;
        this.e = ih0Var;
        this.g = downloadDispatcher;
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName())) && messageAttachment.getFileState() == messageAttachment2.getFileState() && Objects.equals(messageAttachment.getFile(), messageAttachment2.getFile());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, MessageAttachment messageAttachment) {
        if (messageAttachment != null) {
            aVar.Q(messageAttachment);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public c b0(qy1 qy1Var) {
        this.h = qy1Var;
        return this;
    }
}
