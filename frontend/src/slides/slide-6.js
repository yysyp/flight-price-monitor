window.slideDataMap.set(6, `
  <div class="w-[1440px] h-[810px] slide-bg flex flex-col relative overflow-hidden">
    <!-- Header -->
    <div class="h-[100px] flex items-center px-16 border-b-2 border-primary">
      <h1 class="text-[40px] font-bold font-title text-primary">消费习惯与偏好</h1>
    </div>
    
    <!-- Content -->
    <div class="flex-1 px-16 py-6 flex gap-8">
      <!-- Left: Consumption Amount -->
      <div class="w-1/3 flex flex-col gap-4">
        <h3 class="text-xl font-semibold font-title text-neutral mb-2">消费金额分布</h3>
        
        <div class="bg-white rounded-lg shadow-md p-5">
          <div class="flex items-center justify-between mb-3">
            <span class="text-base font-body text-neutral">60-100元</span>
            <span class="text-accent-2 font-bold text-2xl">35%</span>
          </div>
          <div class="w-full bg-gray-200 rounded-full h-2">
            <div class="bg-accent-2 h-2 rounded-full" style="width: 35%"></div>
          </div>
          <p class="text-sm text-neutral mt-2 text-right">最大消费区间</p>
        </div>
        
        <div class="bg-white rounded-lg shadow-md p-5">
          <div class="flex items-center justify-between mb-3">
            <span class="text-base font-body text-neutral">>150元</span>
            <span class="text-primary font-bold text-2xl">13.5%</span>
          </div>
          <div class="w-full bg-gray-200 rounded-full h-2">
            <div class="bg-primary h-2 rounded-full" style="width: 13.5%"></div>
          </div>
          <p class="text-sm text-neutral mt-2 text-right">高端消费群</p>
        </div>
        
        <div class="bg-gradient-to-br from-accent-1 to-accent-2 rounded-lg shadow-md p-4 text-white">
          <p class="text-sm font-body mb-1">客单价特征</p>
          <p class="text-lg font-semibold">中等价位主导,高消费潜力</p>
        </div>
      </div>
      
      <!-- Middle: Consumption Frequency -->
      <div class="w-1/3 flex flex-col gap-4">
        <h3 class="text-xl font-semibold font-title text-neutral mb-2">消费频率</h3>
        
        <div class="bg-white rounded-lg shadow-md p-5">
          <div class="flex items-center gap-3 mb-3">
            <div class="w-8 h-8 bg-primary rounded-full flex items-center justify-center text-white text-sm font-bold">!</div>
            <span class="text-base font-body text-neutral">每周至少1次</span>
          </div>
          <p class="text-sm text-neutral pl-11">大部分消费者习惯</p>
        </div>
        
        <div class="bg-white rounded-lg shadow-md p-5">
          <h4 class="text-base font-body text-neutral font-semibold mb-3">高峰时段</h4>
          <div class="space-y-2">
            <div class="flex items-center gap-2">
              <div class="w-2 h-2 bg-accent-2 rounded-full"></div>
              <span class="text-sm font-body text-neutral">周末、节假日</span>
            </div>
            <div class="flex items-center gap-2">
              <div class="w-2 h-2 bg-accent-1 rounded-full"></div>
              <span class="text-sm font-body text-neutral">工作日晚间</span>
            </div>
          </div>
        </div>
        
        <div class="bg-gradient-to-br from-primary to-accent-1 rounded-lg shadow-md p-4 text-white">
          <p class="text-sm font-body mb-1">消费模式</p>
          <p class="text-lg font-semibold">日常休闲+社交场所</p>
        </div>
      </div>
      
      <!-- Right: Consumer Preferences -->
      <div class="w-1/3 flex flex-col gap-3">
        <h3 class="text-xl font-semibold font-title text-neutral mb-2">消费偏好</h3>
        
        <div class="bg-white rounded-lg shadow-md p-4">
          <div class="flex items-center gap-3">
            <span class="text-2xl">✨</span>
            <div>
              <p class="text-base font-body text-neutral font-semibold">个性新潮</p>
              <p class="text-xs text-neutral">追求新鲜事物</p>
            </div>
          </div>
        </div>
        
        <div class="bg-white rounded-lg shadow-md p-4">
          <div class="flex items-center gap-3">
            <span class="text-2xl">🎯</span>
            <div>
              <p class="text-base font-body text-neutral font-semibold">品质导向</p>
              <p class="text-xs text-neutral">注重服务体验</p>
            </div>
          </div>
        </div>
        
        <div class="bg-white rounded-lg shadow-md p-4">
          <div class="flex items-center gap-3">
            <span class="text-2xl">🎭</span>
            <div>
              <p class="text-base font-body text-neutral font-semibold">环境氛围</p>
              <p class="text-xs text-neutral">社交互动需求</p>
            </div>
          </div>
        </div>
        
        <div class="bg-white rounded-lg shadow-md p-4">
          <div class="flex items-center gap-3">
            <span class="text-2xl">💡</span>
            <div>
              <p class="text-base font-body text-neutral font-semibold">个性化体验</p>
              <p class="text-xs text-neutral">定制化服务偏好</p>
            </div>
          </div>
        </div>
        
        <div class="bg-gradient-to-br from-accent-1 to-accent-2 rounded-lg shadow-md p-4 text-white text-center">
          <p class="text-base font-body font-semibold">社交属性突出</p>
        </div>
      </div>
    </div>
    
    <!-- Bottom Decorative Bar -->
    <div class="absolute bottom-0 left-0 w-full h-2 bg-gradient-to-r from-primary via-accent-1 to-accent-2"></div>
  </div>
`);
