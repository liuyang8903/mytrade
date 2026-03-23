package net.metaquotes.channels;

import defpackage.v11;
import defpackage.w71;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface w {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements w {
        private final String a;
        private final boolean b;
        private final String c;
        private final String d;
        private final ChatDialog e;

        public a(String str, boolean z, String str2, String str3, ChatDialog chatDialog) {
            v11.e(chatDialog, "dialog");
            this.a = str;
            this.b = z;
            this.c = str2;
            this.d = str3;
            this.e = chatDialog;
        }

        @Override // net.metaquotes.channels.w
        public boolean a(w wVar) {
            if (!(wVar instanceof a)) {
                return false;
            }
            a aVar = (a) wVar;
            if (g() != aVar.g() || k() != aVar.k() || n() != aVar.n()) {
                return false;
            }
            ChatDialog chatDialog = this.e;
            long j = chatDialog.lastAccess;
            ChatDialog chatDialog2 = aVar.e;
            if (j != chatDialog2.lastAccess || chatDialog.flags != chatDialog2.flags || !Arrays.equals(chatDialog.avatarHash, chatDialog2.avatarHash) || !v11.a(this.e.name, aVar.e.name)) {
                return false;
            }
            ChatDialog chatDialog3 = this.e;
            long j2 = chatDialog3.titleUser;
            ChatDialog chatDialog4 = aVar.e;
            if (j2 != chatDialog4.titleUser || !v11.a(chatDialog3.titleMessage, chatDialog4.titleMessage)) {
                return false;
            }
            ChatDialog chatDialog5 = this.e;
            long j3 = chatDialog5.author;
            if (j3 != j3) {
                return false;
            }
            String str = chatDialog5.avatar;
            return v11.a(str, str);
        }

        @Override // net.metaquotes.channels.w
        public boolean b(w wVar) {
            return (wVar instanceof a) && e() == ((a) wVar).e();
        }

        public final String c() {
            return this.e.description;
        }

        public final ChatDialog d() {
            return this.e;
        }

        public final long e() {
            return this.e.id;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return v11.a(this.a, aVar.a) && this.b == aVar.b && v11.a(this.c, aVar.c) && v11.a(this.d, aVar.d) && v11.a(this.e, aVar.e);
        }

        public final String f() {
            return this.c;
        }

        public final long g() {
            return this.e.time;
        }

        public final String h() {
            return this.a;
        }

        public int hashCode() {
            String str = this.a;
            int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + w71.a(this.b)) * 31;
            String str2 = this.c;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.d;
            return ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.e.hashCode();
        }

        public final short i() {
            return this.e.titleType;
        }

        public final String j() {
            return this.d;
        }

        public final int k() {
            return this.e.totalUsers;
        }

        public final short l() {
            return this.e.type;
        }

        public final boolean m() {
            return this.b;
        }

        public final boolean n() {
            return this.e.isMuted();
        }

        public final boolean o() {
            return this.e.isPreSubscribe();
        }

        public final boolean p() {
            return this.e.isPrivate();
        }

        public final boolean q() {
            return this.e.isVerified();
        }

        public String toString() {
            return "ChatDialog(title=" + this.a + ", isBanned=" + this.b + ", lastMessageText=" + this.c + ", titleUser=" + this.d + ", dialog=" + this.e + ")";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements w {
        private final String a;
        private final String b;
        private final String c;
        private final LastMessage d;

        public b(String str, String str2, String str3, LastMessage lastMessage) {
            v11.e(str, "title");
            v11.e(str2, "group");
            v11.e(str3, "category");
            v11.e(lastMessage, "lastMessage");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = lastMessage;
        }

        @Override // net.metaquotes.channels.w
        public boolean a(w wVar) {
            if (!(wVar instanceof b)) {
                return false;
            }
            b bVar = (b) wVar;
            return v11.a(this.c, bVar.c) && v11.a(this.b, bVar.b) && v11.a(this.a, bVar.a) && this.d.getId() == bVar.d.getId();
        }

        @Override // net.metaquotes.channels.w
        public boolean b(w wVar) {
            if (!(wVar instanceof b)) {
                return false;
            }
            b bVar = (b) wVar;
            return v11.a(this.c, bVar.c) && v11.a(this.b, bVar.b);
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.b;
        }

        public final LastMessage e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return v11.a(this.a, bVar.a) && v11.a(this.b, bVar.b) && v11.a(this.c, bVar.c) && v11.a(this.d, bVar.d);
        }

        public final String f() {
            return this.a;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "PushDialog(title=" + this.a + ", group=" + this.b + ", category=" + this.c + ", lastMessage=" + this.d + ")";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements w {
        private final int a;

        public c(int i) {
            this.a = i;
        }

        @Override // net.metaquotes.channels.w
        public boolean a(w wVar) {
            return (wVar instanceof c) && this.a == ((c) wVar).a;
        }

        @Override // net.metaquotes.channels.w
        public boolean b(w wVar) {
            return (wVar instanceof c) && this.a == ((c) wVar).a;
        }

        public final int c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.a == ((c) obj).a;
        }

        public int hashCode() {
            return this.a;
        }

        public String toString() {
            return "Title(title=" + this.a + ")";
        }
    }

    boolean a(w wVar);

    boolean b(w wVar);
}
