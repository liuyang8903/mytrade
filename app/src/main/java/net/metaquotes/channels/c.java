package net.metaquotes.channels;

import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c12;
import defpackage.cf0;
import defpackage.m21;
import defpackage.p12;
import defpackage.pq1;
import java.io.File;
import java.util.Objects;
import net.metaquotes.channels.ChatDownloadButtonNew;
import net.metaquotes.channels.c;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c extends m21 {
    private final cf0 e;
    private final d2 f;
    private final DownloadDispatcher g;
    private pq1 h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a extends RecyclerView.d0 {
        private final ChatDownloadButtonNew u;
        private final TextView v;
        private final TextView w;

        public a(View view) {
            super(view);
            this.u = (ChatDownloadButtonNew) view.findViewById(c12.N0);
            this.v = (TextView) view.findViewById(c12.o1);
            this.w = (TextView) view.findViewById(c12.p1);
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
            this.a.setOnClickListener(new View.OnClickListener() { // from class: d9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.a.this.S(c, messageAttachment, view);
                }
            });
            this.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: e9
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

    public c(d2 d2Var, cf0 cf0Var, DownloadDispatcher downloadDispatcher) {
        this.f = d2Var;
        this.e = cf0Var;
        this.g = downloadDispatcher;
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.N;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName())) && messageAttachment.getFileState() == messageAttachment2.getFileState() && Objects.equals(messageAttachment.getFile(), messageAttachment2.getFile());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, MessageAttachment messageAttachment) {
        if (messageAttachment != null) {
            aVar.Q(messageAttachment);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public c b0(pq1 pq1Var) {
        this.h = pq1Var;
        return this;
    }
}
