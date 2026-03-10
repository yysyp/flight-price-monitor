window.slideDataMap.set(5, `
  <div class="w-[1440px] h-[810px] slide-bg flex flex-col relative overflow-hidden">
    <!-- Header -->
    <div class="h-[100px] flex items-center px-16 border-b-2 border-primary">
      <h1 class="text-[40px] font-bold font-title text-primary">年轻人成为消费主力军</h1>
    </div>
    
    <!-- Content -->
    <div class="flex-1 px-16 py-8 flex gap-8">
      <!-- Left: Age Distribution -->
      <div class="w-1/2 flex flex-col gap-6">
        <h3 class="text-2xl font-semibold font-title text-neutral mb-2">年龄分布特征</h3>
        
        <!-- Main Age Group -->
        <div class="bg-gradient-to-br from-primary to-accent-1 rounded-lg shadow-md p-6 text-white">
          <div class="flex justify-between items-center">
            <div>
              <p class="text-base font-body mb-2 opacity-90">主要消费群体</p>
              <p class="text-[56px] font-bold font-title">18-35<span class="text-2xl ml-2">岁</span></p>
              <p class="text-3xl font-bold font-body mt-2">>60%</p>
            </div>
            <div class="text-right">
              <p class="text-base font-body mb-1">主力军</p>
              <p class="text-2xl font-semibold">25-30岁</p>
            </div>
          </div>
        </div>
        
        <!-- Age Groups -->
        <div class="bg-white rounded-lg shadow-md p-5">
          <p class="text-base font-body text-neutral mb-3">细分年龄段</p>
          <div class="space-y-2">
            <div class="flex items-center justify-between">
              <div class="flex items-center gap-2">
                <div class="w-2 h-2 bg-accent-2 rounded-full"></div>
                <span class="text-sm font-body text-neutral">95后、00后</span>
              </div>
              <span class="text-sm font-body text-accent-2">新型酒吧核心客群</span>
            </div>
            <div class="flex items-center justify-between">
              <div class="flex items-center gap-2">
                <div class="w-2 h-2 bg-primary rounded-full"></div>
                <span class="text-sm font-body text-neutral">平均年龄</span>
              </div>
              <span class="font-bold text-lg text-primary">25-30岁</span>
            </div>
          </div>
        </div>
        
        <!-- Gender Distribution -->
        <div class="bg-white rounded-lg shadow-md p-5">
          <p class="text-base font-body text-neutral mb-3">性别分布</p>
          <div class="flex gap-4">
            <div class="flex-1 bg-gray-100 rounded-lg p-4 text-center">
              <p class="text-sm font-body text-neutral mb-1">男性</p>
              <p class="text-3xl font-bold font-title text-primary">55%</p>
            </div>
            <div class="flex-1 bg-gray-100 rounded-lg p-4 text-center">
              <p class="text-sm font-body text-neutral mb-1">女性</p>
              <p class="text-3xl font-bold font-title text-accent-1">45%</p>
              <p class="text-xs text-neutral mt-1">持续↑</p>
            </div>
          </div>
        </div>
      </div>
      
      <!-- Right: Professional & Characteristics -->
      <div class="w-1/2 flex flex-col gap-6">
        <!-- Professional Background -->
        <div class="bg-white rounded-lg shadow-md p-6">
          <h3 class="text-xl font-semibold font-title text-neutral mb-4">职业特征</h3>
          <div class="space-y-3">
            <div class="flex items-center gap-3 p-3 bg-gray-50 rounded-lg">
              <div class="w-10 h-10 bg-primary rounded-full flex items-center justify-center text-white text-lg font-bold">1</div>
              <div>
                <p class="text-base font-body text-neutral font-semibold">白领人群</p>
                <p class="text-sm text-neutral">追求品质生活</p>
              </div>
            </div>
            <div class="flex items-center gap-3 p-3 bg-gray-50 rounded-lg">
              <div class="w-10 h-10 bg-accent-1 rounded-full flex items-center justify-center text-white text-lg font-bold">2</div>
              <div>
                <p class="text-base font-body text-neutral font-semibold">自由职业者</p>
                <p class="text-sm text-neutral">灵活工作时间</p>
              </div>
            </div>
          </div>
        </div>
        
        <!-- Consumer Characteristics -->
        <div class="bg-gradient-to-br from-accent-1 to-accent-2 rounded-lg shadow-md p-6 text-white">
          <h3 class="text-xl font-semibold font-title mb-4">消费特征</h3>
          <div class="grid grid-cols-2 gap-3">
            <div class="bg-white/20 rounded-lg p-3 text-center">
              <p class="text-2xl font-bold">个性</p>
            </div>
            <div class="bg-white/20 rounded-lg p-3 text-center">
              <p class="text-2xl font-bold">品质</p>
            </div>
            <div class="bg-white/20 rounded-lg p-3 text-center">
              <p class="text-2xl font-bold">新潮</p>
            </div>
            <div class="bg-white/20 rounded-lg p-3 text-center">
              <p class="text-2xl font-bold">体验</p>
            </div>
          </div>
        </div>
        
        <!-- Economic Foundation -->
        <div class="bg-white rounded-lg shadow-md p-5 border-l-4 border-primary">
          <div class="flex items-center gap-3">
            <div class="w-10 h-10 bg-primary rounded-full flex items-center justify-center">
              <span class="text-white text-xl">💰</span>
            </div>
            <div>
              <p class="text-base font-body text-neutral font-semibold">具备一定经济基础</p>
              <p class="text-sm text-neutral">拥有较高消费能力和意愿</p>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- Bottom Decorative Bar -->
    <div class="absolute bottom-0 left-0 w-full h-2 bg-gradient-to-r from-primary via-accent-1 to-accent-2"></div>
  </div>
`);
