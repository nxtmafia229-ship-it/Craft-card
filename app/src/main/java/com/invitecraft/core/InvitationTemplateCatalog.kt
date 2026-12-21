package com.invitecraft.core

data class InvitationTemplate(val id:String,val occasion:String,val name:String,val style:String,val isPremium:Boolean,val backgroundStart:Long,val backgroundEnd:Long,val accent:Long,val headline:String,val subtitle:String)
object InvitationTemplateCatalog {
 val all=listOf(
 t("wed-royal","Wedding","Royal Vows","Royal",true,0xFF32113F,0xFF8A315D,0xFFE5BD72,"शुभ विवाह","A celebration of forever"),
 t("wed-floral","Wedding","Garden Romance","Floral",false,0xFFFFF0E8,0xFFE8C6C9,0xFF9A526B,"Wedding Invitation","Together with our families"),
 t("bday-pop","Birthday","Confetti Pop","Modern",false,0xFFFFD7B5,0xFFFF9C9C,0xFF8B3C68,"Happy Birthday","Let's celebrate!"),
 t("bday-midnight","Birthday","Midnight Gold","Royal",true,0xFF17233F,0xFF394B70,0xFFFFD36E,"Birthday Celebration","An evening to remember"),
 t("ann-floral","Anniversary","Blush Petals","Floral",false,0xFFF9E5E5,0xFFE8BFCB,0xFF9D526D,"Together Forever","Celebrating our journey"),
 t("ann-classic","Anniversary","Classic Elegance","Minimal",true,0xFFEEE6D8,0xFFD4C2A4,0xFF73553D,"Anniversary Dinner","A toast to us"),
 t("fest-diya","Festival","Diya Glow","Traditional",false,0xFF7A271D,0xFFE78B32,0xFFFFD67A,"शुभ दीपावली","Light, love & happiness"),
 t("fest-mandala","Festival","Mandala Gold","Royal",true,0xFF173D3A,0xFF287A65,0xFFE9C46A,"Festive Greetings","Wishing you joy & prosperity"),
 t("eng-rose","Engagement","Rose Promise","Floral",false,0xFFF5E4E8,0xFFD9A8B7,0xFF95516B,"The Ring Ceremony","A promise begins"),
 t("eng-regal","Engagement","Regal Roka","Traditional",true,0xFF4A1E36,0xFF9A5268,0xFFE6C27A,"सगाई समारोह","Please join our families"),
 t("baby-cloud","Baby Shower","Little Cloud","Minimal",false,0xFFE4F0F4,0xFFB8D5E2,0xFF648CA2,"A Little One Is On The Way","Join us for the baby shower"),
 t("baby-bloom","Baby Shower","Blooming Joy","Floral",true,0xFFF9E9D9,0xFFE9C7B1,0xFFB77B61,"Godh Bharai","Blessings for the little one"),
 t("custom-arch","Custom Event","Modern Arch","Modern",false,0xFFE8E4F6,0xFFC7C0E5,0xFF67559D,"You're Invited","A special day, a special gathering"),
 t("custom-heritage","Custom Event","Heritage Motif","Traditional",true,0xFF25433B,0xFF718B68,0xFFE2C27C,"शुभ अवसर","An invitation to celebrate")
 )
 fun forOccasion(occasion:String)=all.filter{it.occasion.equals(occasion,true)}
 private fun t(id:String,o:String,n:String,s:String,p:Boolean,a:Long,b:Long,c:Long,h:String,sub:String)=InvitationTemplate(id,o,n,s,p,a,b,c,h,sub)
}