package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;
import java.util.Arrays;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatServiceMessage;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.EnrichMessageTag;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.QuoteMessageTag;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lw implements kw {
    private final Context a;
    private final d2 b;
    private final pz2 c;
    private final cf0 d;
    private final DownloadDispatcher e;
    private final long f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements lr0 {
        final /* synthetic */ long m;

        a(long j) {
            this.m = j;
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public pi0 g(bx0 bx0Var) {
            pi0 pi0Var = new pi0();
            if (bx0Var != null) {
                lw.this.j(pi0Var, bx0Var);
                if (bx0Var instanceof ChatServiceMessage) {
                    lw.this.l(this.m, pi0Var, (ChatServiceMessage) bx0Var);
                    return pi0Var;
                }
                if (bx0Var instanceof ChatMessage) {
                    lw.this.k(this.m, pi0Var, (ChatMessage) bx0Var);
                }
            }
            return pi0Var;
        }
    }

    public lw(Context context, d2 d2Var, pz2 pz2Var, cf0 cf0Var, DownloadDispatcher downloadDispatcher) {
        this.b = d2Var;
        this.a = context;
        this.c = pz2Var;
        this.d = cf0Var;
        this.e = downloadDispatcher;
        this.f = d2Var.D();
    }

    private EnrichMessageTag e(ChatMessage chatMessage) {
        return (EnrichMessageTag) d71.a(chatMessage.getTags(), EnrichMessageTag.class);
    }

    private Integer f(ChatMessage chatMessage, ChatDialog chatDialog) {
        if (chatMessage.getId() < 0 || chatDialog.totalUsers <= 1 || chatMessage.author != this.b.D()) {
            return null;
        }
        return Integer.valueOf(chatMessage.getId() <= chatDialog.lastSeen ? u02.l : u02.m);
    }

    private Integer g(ChatMessage chatMessage) {
        if (chatMessage.isError()) {
            return Integer.valueOf(u02.r);
        }
        if (chatMessage.isPending()) {
            return Integer.valueOf(u02.R);
        }
        return null;
    }

    private int h(ChatMessage chatMessage) {
        return chatMessage.isError() ? j02.m : j02.n;
    }

    private pi0 i(ChatMessage chatMessage) {
        QuoteMessageTag quoteMessageTag = (QuoteMessageTag) d71.a(chatMessage.getTags(), QuoteMessageTag.class);
        ChatMessage k0 = quoteMessageTag != null ? this.b.k0(quoteMessageTag.getMessageId()) : null;
        if (k0 == null) {
            return null;
        }
        pi0 pi0Var = new pi0();
        j(pi0Var, k0);
        k(k0.dialogId, pi0Var, k0);
        return pi0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(pi0 pi0Var, bx0 bx0Var) {
        pi0Var.D(bx0Var.getId());
        if (bx0Var instanceof ChatMessage) {
            ChatMessage chatMessage = (ChatMessage) bx0Var;
            pi0Var.y(chatMessage.dialogId);
            pi0Var.K(chatMessage.sendingId);
            pi0Var.w(chatMessage.author);
            pi0Var.F(chatMessage.payload);
            pi0Var.M(chatMessage.time);
            pi0Var.C(chatMessage.flags);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j, pi0 pi0Var, ChatMessage chatMessage) {
        BitmapDrawable c;
        ChatDialog J = this.b.J(j);
        if (J == null) {
            return;
        }
        ChatUser l1 = this.b.l1(chatMessage.author);
        pi0Var.x(l1);
        pi0Var.t(chatMessage.author == this.f);
        String b = ty.b(l1);
        pi0Var.N(J.isChannel() ? jd0.a(J) : b);
        if (J.isChannel()) {
            b = jd0.a(J);
        }
        pi0Var.O(ChatUser.generateAvatar(b));
        pi0Var.F(chatMessage.payload);
        pi0Var.H(f(chatMessage, J));
        pi0Var.I(g(chatMessage));
        pi0Var.J(h(chatMessage));
        pi0Var.G(i(chatMessage));
        EnrichMessageTag e = e(chatMessage);
        if (e != null) {
            pi0Var.z(e);
            ni0 preview = e.getPreview();
            if (preview != null && (c = this.c.c(Arrays.toString(preview.a()))) != null) {
                pi0Var.A(c.getBitmap());
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MessageAttachment messageAttachment : chatMessage.getAttachments()) {
            if (messageAttachment != null) {
                if (messageAttachment.isImage()) {
                    messageAttachment.setMiniature(this.b.n0(messageAttachment));
                    BitmapDrawable c2 = this.c.c(Long.valueOf(messageAttachment.getId()));
                    if (c2 != null && c2.getBitmap() != null) {
                        messageAttachment.setFullImage(c2.getBitmap());
                    }
                    arrayList.add(messageAttachment);
                } else {
                    int i = this.e.i(messageAttachment.getId());
                    messageAttachment.setFile(this.d.b(messageAttachment));
                    messageAttachment.setFileState(i);
                    arrayList2.add(messageAttachment);
                }
            }
        }
        pi0Var.E(arrayList);
        pi0Var.B(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(long j, pi0 pi0Var, ChatServiceMessage chatServiceMessage) {
        ChatDialog J = this.b.J(j);
        if (J == null) {
            return;
        }
        pi0Var.L(true);
        ChatUser l1 = this.b.l1(chatServiceMessage.author);
        if (this.a != null) {
            pi0Var.N(new ie1().a(this.a.getResources(), chatServiceMessage, J, l1));
        }
    }

    @Override // defpackage.kw
    public lr0 a(long j) {
        return new a(j);
    }
}
